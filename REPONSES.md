# Réponses — Partie 1 (IsepCash JDBC)

## Question 1 — Rôle de `pom.xml`
Le fichier `pom.xml` est le fichier de configuration de Maven. Il définit l'identité du projet (`groupId`, `artifactId`, `version`), la version de Java utilisée (Java 21), les dépendances nécessaires comme le pilote MySQL (`mysql-connector-j` en version `9.1.0`) ainsi que les plugins comme `exec-maven-plugin` pour compiler et exécuter le programme avec `mvn compile exec:java`.

## Question 2 — Organisation des dossiers (`src/main/java` et `src/main/resources`)
- `src/main/java` contient le code source Java organisé selon les packages (ici `sn.isep.isepcash.Main`).
- `src/main/resources` contient les fichiers de ressources associés à l'application (fichiers de configuration, propriétés, requêtes ou scripts), qui sont copiés dans le classpath lors de la compilation.

## Question 3 — Dépendances et `mvn dependency:tree`
La commande `mvn dependency:tree` affiche l'arbre complet des dépendances directes et transitives du projet. Elle permet notamment de vérifier la présence de `com.mysql:mysql-connector-j:jar:9.1.0` ainsi que de ses dépendances transitives (comme `com.google.protobuf:protobuf-java:jar:4.26.1`).

## Question 4 — Intérêt de Maven et de `.gitignore`
- **Maven** standardise la structure du projet, télécharge automatiquement les bibliothèques nécessaires et automatise la compilation et l'exécution (`mvn compile exec:java`).
- **`.gitignore`** évite d'envoyer sur GitHub les fichiers générés ou sensibles (comme le dossier `target/` produit par Maven ou les fichiers de configuration locaux), gardant un dépôt propre.
