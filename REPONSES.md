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
![alt text](image.png)## Question 5 : MySQL arrêté
Message obtenu : com.mysql.cj.jdbc.exceptions.CommunicationsException: Communications link failure. The last packet sent successfully to the server was 0 milliseconds ago. The driver has not received any packets from the server.
Explication : le serveur MySQL est arrêté, donc le driver ne reçoit aucune réponse sur le port 3306.## Question 7 : mot de passe sur GitHub
Un dépôt public est lisible par tous, et Git garde tout l'historique : même supprimé plus tard, le mot de passe reste récupérable dans les anciens commits. Des robots cherchent en permanence des identifiants sur GitHub, et un mot de passe réutilisé ailleurs mettrait d'autres comptes en danger.## Question 8 : DROP TABLE IF EXISTS
Il supprime la table si elle existe, pour repartir d'un état propre. Sans cette ligne, au deuxième lancement le CREATE TABLE échoue car la table compte existe déjà (erreur « Table 'compte' already exists »).

## Question 9 : executeQuery
SHOW COLUMNS renvoie des lignes (un ResultSet), donc on utilise executeQuery. executeUpdate sert aux requêtes qui modifient (CREATE, INSERT, UPDATE, DELETE) et renvoie seulement le nombre de lignes touchées.## Question 5 : MySQL arrêté
Message : ...

## Question 6 : dépendance retirée
Erreur : ...

## Question 7 : mot de passe sur GitHub
...

## Question 8 : DROP TABLE IF EXISTS
...

## Question 9 : executeQuery
...