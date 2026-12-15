# Penguin Backrooms

Mod horreur Fabric pour **Minecraft Java 26.3**. Un magasin abandonné généré dans
l'overworld cache un passage vers le **Niveau 0** : un labyrinthe infini de moquette
humide, de papier peint jauni et de néons qui bourdonnent — hanté par des
**pingouins screameurs**.

## Installation (joueur)

1. Installe le [Fabric Loader](https://fabricmc.net/use/) pour Minecraft **26.3**.
2. Dépose `penguin-backrooms-0.1.0.jar` (artefact GitHub Actions) dans le dossier `mods`
   avec [Fabric API](https://modrinth.com/mod/fabric-api) (`0.169.x+26.3`).
3. Java 25 requis (fourni par le launcher Fabric).

## Contenu

### Le monde

- **Structure « Le Magasin »** : rarement générée en surface de l'overworld
  (béton, néons, un passage… ne rentre pas si tu n'es pas prêt).
- **Dimension `penguin_backrooms:level_0`** : monde plat infini généré par le mod,
  labyrinthe procédural de murs en papier peint avec plafond de dalles et néons.
- **Objet « Ticket des Backrooms »** (craft : papier + perle de l'End + encre
  lumineuse) : téléporte vers le niveau 0 et permet d'en sortir. Marcher dans le
  passage du magasin fonctionne aussi.

### Le pingouin screameur

- Apparaît naturellement dans le niveau 0 (Œuf de pingouin maudit disponible en
  créatif / `/give`).
- Quand tu t'approches à moins de 6 blocs : **hurlement**, obscurité et lenteur.

### Horreur ambiante

- Dans le niveau 0 : accès aléatoires à l'obscurité, chuchotements à l'écran,
  bourdonnement sonore (sons générés par le mod).
- Toutes les textures, le logo et les sons du mod sont originaux.

### Le mod et ta machine (périmètre volontairement limité et transparent)

- **Dossier de fichiers** : à la première exécution le mod crée
  `<répertoire du jeu>/penguin_backrooms/` contenant `README.txt`,
  `config.json` et `scare_log.txt`. **C'est le seul endroit où le mod écrit.**
  Il ne lit aucun autre fichier et n'en supprime aucun.
- **Écrans secondaires** : lors d'un scream, si un scare a lieu et que tu as
  plusieurs écrans, une fenêtre plein écran « pingouin » s'affiche ~1,5 s sur
  les écrans secondaires uniquement (l'écran de jeu est laissé intact).
- **Téléphone (Android ou iOS)** : installe l'application [ntfy](https://ntfy.sh),
  choisis un sujet (ex. `backrooms-filou-4213`) et renseigne
  `"ntfy_topic_url": "https://ntfy.sh/backrooms-filou-4213"` dans `config.json`.
  Le mod t'enverra une notification push à chaque scream. La même méthode
  fonctionne sous iOS, ce qui donne l'équivalent de la version Android.

## Compilation

```bash
./gradlew build        # artefact : build/libs/penguin-backrooms-0.1.0.jar
./gradlew runClient    # lance un client de test
```

Le workflow GitHub Actions (`.github/workflows/build.yml`) compile automatiquement
à chaque push et publie le jar en artefact.

## Structure du projet

- `src/main/java` : registres (blocs, items, entité, sons, features, onglet
  créatif), features de génération (magasin, labyrinthe), entité
  `ScreamerPenguinEntity`, pont externe (`ExternalScareBridge`).
- `src/client/java` : modèle/rendu du pingouin, gestion des scares multi-écrans.
- `src/main/resources/assets` : textures, modèles, sons (`.ogg`), langues
  (`fr_fr`, `en_us`), icône du mod.
- `src/main/resources/data` : dimension `level_0`, dimension type, biome
  (format 26.3 avec `attributes`), features configurées, loot tables, recette.

## À vérifier avant de compiler ailleurs

- Les signatures 26.3 utilisées ont été validées contre les jars officiels
  (mappings Mojang) : `Feature` (interface, `MapCodec` dans
  `BuiltInRegistries.FEATURE_TYPE`), `EntityType.Builder.build(ResourceKey)`,
  `Item.use` retournant `InteractionResult`, rendu par render-state.
- Le format data-driven 26.3 (`biome.attributes`, `worldgen/feature/`,
  `dimension_type.attributes`) a été copié sur les fichiers vanilla extraits
  du jar 26.3. Le JSON est validé syntaxiquement ; un test `runClient` en jeu
  reste recommandé pour vérifier les données de worldgen au chargement.
- Les spawns naturels du pingouin dépendent de la règle de placement par
  défaut (`ON_GROUND`) — non personnalisés.

## Licence

CC0-1.0 (voir `LICENSE`).
