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
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.lefilou.penguinbackrooms.PenguinBackrooms;

import net.fabricmc.loader.api.FabricLoader;

public final class ExternalScareBridge {
	private static final DateTimeFormatter TIMESTAMP = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
	private static final Pattern TOPIC_PATTERN = Pattern.compile("\"ntfy_topic_url\"\\s*:\\s*\"([^\"]+)\"");
	private static final Path FOLDER = FabricLoader.getInstance().getGameDir().resolve("penguin_backrooms");
	private static final HttpClient HTTP = HttpClient.newBuilder()
			.connectTimeout(Duration.ofSeconds(5))
			.build();

	public static void ensureFiles() {
		try {
			Files.createDirectories(FOLDER);
			Path readme = FOLDER.resolve("README.txt");
			if (Files.notExists(readme)) {
				Files.writeString(readme, """
						Penguin Backrooms - dossier du mod
						==================================
						Ce dossier est le seul endroit sur ton ordinateur ou le mod ecrit des fichiers.

						- scare_log.txt : journal des evenements (screams, teleports, scares)
						- config.json   : configuration du compagnon telephone (ntfy) et des effets

						Pour recevoir les evenements du mod sur ton telephone (Android ou iOS) :
						1. Installe l'application ntfy (https://ntfy.sh)
						2. Choisis un nom de sujet unique, par exemple : backrooms-filou-4213
						3. Reporte-le dans config.json : "ntfy_topic_url": "https://ntfy.sh/backrooms-filou-4213"
						""", StandardCharsets.UTF_8);
			}
			Path config = FOLDER.resolve("config.json");
			if (Files.notExists(config)) {
				JsonObject json = new JsonObject();
				json.addProperty("ntfy_topic_url", "");
				json.addProperty("scare_windows", true);
				Files.writeString(config, json.toString(), StandardCharsets.UTF_8);
			}
			Path log = FOLDER.resolve("scare_log.txt");
			if (Files.notExists(log)) {
				Files.createFile(log);
			}
		} catch (IOException e) {
			PenguinBackrooms.LOGGER.warn("Impossible de creer le dossier du mod", e);
		}
	}

	public static synchronized void log(String event) {
		try {
			Path log = FOLDER.resolve("scare_log.txt");
			String line = "[" + LocalDateTime.now().format(TIMESTAMP) + "] " + event + System.lineSeparator();
			Files.writeString(log, line, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
		} catch (IOException e) {
			PenguinBackrooms.LOGGER.debug("Echec ecriture scare_log", e);
		}
	}

	public static void onScream(String player) {
		log("SCREAM joueur=" + player);
		sendNtfy("Un pingouin t'a trouve, " + player + ". Ne te retourne pas.");
	}

	public static boolean scareWindowsEnabled() {
		try {
			Path config = FOLDER.resolve("config.json");
			if (Files.notExists(config)) {
				return true;
			}
			String content = Files.readString(config, StandardCharsets.UTF_8);
			if (content.contains("\"scare_windows\"") && content.contains("false")) {
				Pattern pattern = Pattern.compile("\"scare_windows\"\\s*:\\s*(true|false)");
				Matcher matcher = pattern.matcher(content);
				if (matcher.find()) {
					return Boolean.parseBoolean(matcher.group(1));
				}
			}
			return true;
		} catch (IOException e) {
			return true;
		}
	}

	private static void sendNtfy(String message) {
		try {
			Path config = FOLDER.resolve("config.json");
			if (Files.notExists(config)) {
				return;
			}
			String content = Files.readString(config, StandardCharsets.UTF_8);
			Matcher matcher = TOPIC_PATTERN.matcher(content);
			if (!matcher.find()) {
				return;
			}
			String topic = matcher.group(1).trim();
			if (topic.isBlank() || !topic.startsWith("http")) {
				return;
			}
			HttpRequest request;
			try {
				request = HttpRequest.newBuilder(URI.create(topic))
						.timeout(Duration.ofSeconds(10))
						.header("Title", "Penguin Backrooms")
						.header("Priority", "high")
						.header("Tags", "penguin")
						.POST(HttpRequest.BodyPublishers.ofString(message, StandardCharsets.UTF_8))
						.build();
			} catch (IllegalArgumentException e) {
				PenguinBackrooms.LOGGER.warn("URL ntfy invalide dans config.json, notification ignorée");
				return;
			}
			HTTP.sendAsync(request, HttpResponse.BodyHandlers.discarding())
					.exceptionally(e -> {
						PenguinBackrooms.LOGGER.debug("Notification ntfy echouee", e);
						return null;
					});
		} catch (IOException e) {
			PenguinBackrooms.LOGGER.debug("Notification ntfy echouee", e);
		}
	}

	private ExternalScareBridge() {
	}
}
