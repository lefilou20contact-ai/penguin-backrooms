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

## Version Horizon (playhorizon.dev)

[Horizon](https://playhorizon.dev) est une réécriture de Minecraft 26.3 en Rust.
**Horizon n'exécute pas les jars de mods Java** : le portage officiel des données
d'un mod Fabric passe par un *content mod* Horizon (fichier `.hmod`, sans code).

Le dossier `horizon/` contient cette version data-only, construite par le workflow
`.github/workflows/horizon.yml` (artefact `penguin_backrooms.hmod`).

### Ce que la version Horizon contient

- Les **7 blocs** (moquette, papiers peints, dalle, néon lumineux, béton, passage),
  avec leurs textures, modèles, noms, loot tables et tags d'outils.
- Les **2 items** (ticket des Backrooms, œuf de pingouin) et la recette du ticket.
- Comportements calqués sur un bloc vanilla proche (*template*) : dureté, lumière,
  sons et résistance aux explosions.

### Ce qu'elle ne contient pas (et pourquoi)

Horizon ne peut pas exécuter le code Java du mod, donc :

- **Pas de pingouin screameur** (entité + IA) ni d'œuf fonctionnel.
- **Pas de téléportation** : le « Passage des Backrooms » devient un bloc noir
  incassable décoratif, le ticket un item simple.
- **Pas de dimension `level_0`, ni de labyrinthe ou de magasin générés** : ils
  sont produits par du code Java (`MallFeature`, `BackroomsMazeFeature`).
- **Pas de scares** (fenêtres secondaires, notifications ntfy, dossier de config).
- Les **sons personnalisés** sont absents (seuls des sons vanilla peuvent être
  référencés par un content mod).

Un portage complet demanderait un *native mod* Horizon (Rust, compilé par le
lanceur, épinglé à une build précise du jeu) : chantier distinct, non commencé.

### Installation dans Horizon

1. Récupère `penguin_backrooms.hmod` (artefact GitHub Actions, ou
   `cargo horizon-mod build` dans `horizon/`).
2. Dépose-le dans le dossier de jeu d'Horizon : `horizon-mods/`.
3. Ajoute `mod.penguin_backrooms:true` à `horizon-mods.txt` (à côté de
   `options.txt`), puis relance le jeu — ou installe-le via la page **Mods**
   du lanceur.

Pour tester en développement : `--dev-mod "/chemin/vers/horizon"` dans les
arguments de jeu du lanceur.

### À vérifier en jeu (Horizon)

- Les tags d'outils utilisent `data/minecraft/tags/block/mineable/`, tel que
  documenté par la page *Content mods* d'Horizon (api 0.2) ; le chargement réel
  de ce chemin doit être confirmé sur une installation Horizon récente.
- Rendu des modèles/textures et loot tables : mêmes formats que les packs
  vanilla 26.3, mais non testés dans Horizon depuis ce dépôt.

## Compilation

La compilation est automatisée par GitHub Actions à chaque push et pull request.
Le JAR est disponible dans les artefacts du workflow.

Pour compiler localement :

```bash
./gradlew build
./gradlew runClient
```

## Structure du projet

- `src/main/java` : initialisation, registres, entité, monde et intégrations.
- `src/client/java` : rendu du pingouin et effets client.
- `src/main/resources/assets` : textures, modèles, sons et langues.
- `src/main/resources/data` : dimension, biome et données de génération.
- `horizon/` : version Horizon (content mod `.hmod`, data-only).
- `.github/workflows/build.yml` : compilation continue Fabric.
- `.github/workflows/horizon.yml` : construction continue du `.hmod` Horizon.

## Version ciblée

- Minecraft Java : **26.3**
- Fabric Loader : **0.20.1**
- Fabric Loom : **1.19-SNAPSHOT**
- Java : **25**

Les données de génération et les événements doivent encore être testés en jeu sur
une installation propre de Minecraft 26.3.

## Licence

CC0-1.0 (voir `LICENSE`).
