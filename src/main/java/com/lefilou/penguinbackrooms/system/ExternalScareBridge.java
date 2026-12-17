package com.lefilou.penguinbackrooms.system;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.lefilou.penguinbackrooms.PenguinBackrooms;

import net.fabricmc.loader.api.FabricLoader;

/**
 * Optional bridge to the player's own mod folder and phone notification topic.
 * This class never scans the computer or reads files outside the mod folder.
 */
public final class ExternalScareBridge {
    private static final DateTimeFormatter TIMESTAMP = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private static final Path FOLDER = FabricLoader.getInstance().getGameDir().resolve("penguin_backrooms");
    private static final Path CONFIG = FOLDER.resolve("config.json");
    private static final Path LOG = FOLDER.resolve("scare_log.txt");
    private static final HttpClient HTTP = HttpClient.newBuilder().build();

    public static void ensureFiles() {
        try {
            Files.createDirectories(FOLDER);
            Path readme = FOLDER.resolve("README.txt");
            if (Files.notExists(readme)) {
                Files.writeString(readme, """
                        Penguin Backrooms - dossier du mod
                        ==================================
                        Le mod cree et utilise uniquement ce dossier.

                        - scare_log.txt : journal local des evenements.
                        - config.json : options facultatives pour les effets externes.

                        Par defaut, les fenetres sur les ecrans secondaires et les notifications
                        telephone sont desactivees. Active-les uniquement si tu le souhaites.
                        Les notifications utilisent exclusivement https://ntfy.sh/<topic>.
                        """, StandardCharsets.UTF_8);
            }
            if (Files.notExists(CONFIG)) {
                JsonObject json = new JsonObject();
                json.addProperty("scare_windows", false);
                json.addProperty("phone_notifications_enabled", false);
                json.addProperty("ntfy_topic_url", "");
                Files.writeString(CONFIG, json.toString() + System.lineSeparator(), StandardCharsets.UTF_8);
            }
            if (Files.notExists(LOG)) {
                Files.createFile(LOG);
            }
        } catch (IOException e) {
            PenguinBackrooms.LOGGER.warn("Impossible de creer le dossier du mod", e);
        }
    }

    public static boolean areScreenScaresEnabled() {
        JsonObject config = readConfig();
        return config != null && config.has("scare_windows")
                && config.get("scare_windows").isJsonPrimitive()
                && config.get("scare_windows").getAsBoolean();
    }

    public static synchronized void log(String event) {
        try {
            String line = "[" + LocalDateTime.now().format(TIMESTAMP) + "] " + event + System.lineSeparator();
            Files.writeString(LOG, line, StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            PenguinBackrooms.LOGGER.debug("Echec ecriture scare_log", e);
        }
    }

    public static void onScream(String player) {
        log("SCREAM joueur=" + player);
        sendNtfy("Un pingouin t'a trouve. Ne te retourne pas.");
    }

    private static void sendNtfy(String message) {
        JsonObject config = readConfig();
        if (config == null
                || !config.has("phone_notifications_enabled")
                || !config.get("phone_notifications_enabled").getAsBoolean()
                || !config.has("ntfy_topic_url")) {
            return;
        }

        try {
            String topic = config.get("ntfy_topic_url").getAsString().trim();
            URI uri = URI.create(topic);
            String path = uri.getPath();
            if (!"https".equalsIgnoreCase(uri.getScheme())
                    || !"ntfy.sh".equalsIgnoreCase(uri.getHost())
                    || uri.getUserInfo() != null
                    || uri.getQuery() != null
                    || uri.getFragment() != null
                    || path == null
                    || !path.matches("/[A-Za-z0-9_-]{1,64}")) {
                PenguinBackrooms.LOGGER.warn("Notification ignoree : configure une URL https://ntfy.sh/<topic> valide.");
                return;
            }

            HttpRequest request = HttpRequest.newBuilder(uri)
                    .header("Title", "Penguin Backrooms")
                    .header("Priority", "default")
                    .header("Tags", "penguin")
                    .POST(HttpRequest.BodyPublishers.ofString(message, StandardCharsets.UTF_8))
                    .build();
            HTTP.sendAsync(request, HttpResponse.BodyHandlers.discarding())
                    .exceptionally(e -> {
                        PenguinBackrooms.LOGGER.debug("Notification ntfy echouee", e);
                        return null;
                    });
        } catch (IllegalArgumentException | IOException e) {
            PenguinBackrooms.LOGGER.debug("Configuration ntfy invalide", e);
        }
    }

    private static JsonObject readConfig() {
        try {
            if (Files.notExists(CONFIG)) {
                return null;
            }
            return JsonParser.parseString(Files.readString(CONFIG, StandardCharsets.UTF_8)).getAsJsonObject();
        } catch (IOException | RuntimeException e) {
            PenguinBackrooms.LOGGER.debug("Configuration du mod illisible", e);
            return null;
        }
    }

    private ExternalScareBridge() {
    }
}
