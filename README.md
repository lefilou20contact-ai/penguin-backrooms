# Penguin Backrooms

Mod horreur Fabric pour **Minecraft Java 26.3**. Un magasin abandonné généré dans
l'overworld cache un passage vers le **Niveau 0** : un labyrinthe infini de moquette
humide, de papier peint jauni et de néons qui bourdonnent — hanté par des
**pingouins screameurs**.

## Installation (joueur)

1. Installe le [Fabric Loader](https://fabricmc.net/use/) pour Minecraft **26.3**.
2. Dépose le fichier JAR produit par GitHub Actions dans le dossier `mods`,
   avec [Fabric API](https://modrinth.com/mod/fabric-api) compatible 26.3.
3. Java 25 requis.

## Contenu

### Le monde

- **Structure « Le Magasin »** : générée rarement en surface de l'overworld.
- **Dimension `penguin_backrooms:level_0`** : labyrinthe procédural généré par le mod.
- **Objet « Ticket des Backrooms »** : permet d'entrer dans le niveau 0 et d'en sortir.
- Architecture et ambiance dédiées au niveau 0.

### Le pingouin screameur

- Apparaît naturellement dans le niveau 0.
- À proximité, il peut déclencher un hurlement et des effets de statut.
- Un œuf de pingouin maudit est disponible pour les tests en créatif.

### Horreur ambiante

- Événements aléatoires d'obscurité et de chuchotements.
- Sons d'ambiance et identité graphique propres au mod.
- Les effets sont conçus pour être réglables et ne doivent pas gêner l'utilisation normale de l'ordinateur.

## Intégrations ordinateur et téléphone — facultatives

Le mod ne cherche pas à accéder à l'ordinateur complet. Il crée et utilise uniquement
le dossier `<répertoire du jeu>/penguin_backrooms/` :

- `README.txt` : explications.
- `config.json` : préférences facultatives.
- `scare_log.txt` : journal local des événements.

Il ne parcourt pas les documents personnels, ne lit pas les autres fichiers et ne
supprime aucun fichier.

### Écrans secondaires

Les fenêtres de scare sur les écrans secondaires sont **désactivées par défaut**.
Pour les activer volontairement, modifie `config.json` :

```json
{
  "scare_windows": true,
  "phone_notifications_enabled": false,
  "ntfy_topic_url": ""
}
```

Les fenêtres ne s'affichent que sur les écrans secondaires et se ferment automatiquement.
Tu peux remettre `scare_windows` à `false` à tout moment.

### Téléphone Android / iOS

Les notifications sont **désactivées par défaut**. Pour les activer, configure
un sujet ntfy personnel, puis renseigne les deux options suivantes :

```json
{
  "scare_windows": false,
  "phone_notifications_enabled": true,
  "ntfy_topic_url": "https://ntfy.sh/TON_SUJET"
}
```

Le mod n'envoie une notification qu'après activation explicite et accepte uniquement
une URL HTTPS sur l'hôte `ntfy.sh`. Le même mécanisme de notification peut être utilisé
sur Android et iOS avec un client compatible.

Ne partage pas publiquement l'URL de ton sujet : toute personne qui la connaît peut
potentiellement y publier ou s'y abonner.

## Versions et compilation automatique

Le dépôt prépare trois livrables séparés :

- **Fabric / Minecraft Java 26.3** : le mod complet en Java, compilé par le workflow `build`.
- **Horizon 26.3 (Rust/WASM)** : un paquet `.hmod` combinant le contenu décoratif et un hook Rust exécuté dans le bac à sable WebAssembly. Le magasin généré, la dimension, le modèle/IA du pingouin et les événements Fabric restent à porter séparément.
- **Android** : l'application compagnon dans `android-companion/` est compilée en APK par `Android companion`. Elle propose une réception ntfy facultative par vérification périodique Android (pas instantanée).

Les compilations se font sur GitHub Actions. Les fichiers générés sont disponibles dans les artefacts des workflows correspondants. Aucun de ces builds ne remplace un test réel dans le jeu ou sur téléphone.

## Téléchargements

Les trois builds sont indépendants et sont publiés dans les artefacts GitHub Actions :

- **Fabric (.jar)** : [workflow de compilation Fabric](https://github.com/lefilou20contact-ai/penguin-backrooms/actions/workflows/build.yml).
- **Android (.apk)** : [workflow de l'application compagnon](https://github.com/lefilou20contact-ai/penguin-backrooms/actions/workflows/android-companion.yml). L'APK actuel est une build debug.
- **Horizon Rust/WASM (.hmod)** : [workflow de la version Horizon](https://github.com/lefilou20contact-ai/penguin-backrooms/actions/workflows/horizon.yml).

Pour Android, télécharge l'artefact ZIP du workflow et extrais le fichier APK. Pour Horizon, place le fichier `.hmod` dans le dossier `horizon-mods/` de l'instance, puis active le mod dans l'écran Mods du launcher. La version Horizon utilise du WebAssembly sandboxé ; elle n'exécute pas le code Fabric Java.

## Structure du projet

- `src/main/java` : initialisation, registres, entité, monde et intégrations.
- `src/client/java` : rendu du pingouin et effets client.
- `src/main/resources/assets` : textures, modèles, sons et langues.
- `src/main/resources/data` : dimension, biome et données de génération.
- `.github/workflows/build.yml` : compilation continue.

## Version ciblée

- Minecraft Java : **26.3**
- Fabric Loader : **0.20.1**
- Fabric Loom : **1.19-SNAPSHOT**
- Java : **25**

Les données de génération et les événements doivent encore être testés en jeu sur
une installation propre de Minecraft 26.3.

## Licence

CC0-1.0 (voir `LICENSE`).
