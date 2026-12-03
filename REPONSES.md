# Réponses — Partie 1 (IsepCash JDBC)

## Question 1 — Rôle de `pom.xml`
Le fichier `pom.xml` est le fichier de configuration de Maven. Il définit l'identité du projet (`groupId`, `artifactId`, `version`), la version de Java utilisée (Java 21), les dépendances nécessaires comme le pilote MySQL (`mysql-connector-j` en version `9.1.0`) ainsi que les plugins comme `exec-maven-plugin` pour compiler et exécuter le programme avec `mvn compile exec:java`.

## Question 2 — Organisation des dossiers (`src/main/java` et `src/main/resources`)
- `src/main/java` contient le code source Java organisé selon les packages (ici `sn.isep.isepcash.Main`).
- `src/main/resources` contient les fichiers de ressources associés à l'application (fichiers de configuration, propriétés, requêtes ou scripts), qui sont copiés dans le classpath lors de la compilation.

## Question 3 — Dépendances et `mvn dependency:tree`
La commande `mvn dependency:tree` affiche l'arbre complet des dépendances directes et transitives du projet. Elle permet notamment de vérifier la présence de `com.mysql:mysql-connector-j:jar:9.1.0` ainsi que de ses dépendances transitives (comme `com.google.protobuf:protobuf-java:jar:4.26.1`).

## Question 4 — Intérêt de Maven et de `.gitignore`
- **Maven** standardise la structure du projet, télécharge automatiquement les bibliothèques nécessaires et automatise la compilation et l'exécution (`mvn compile exec:java`)
## Question 5 : MySQL arrêté
Message : com.mysql.cj.jdbc.exceptions.CommunicationsException: Communications link failure. The last packet sent successfully to the server was 0 milliseconds ago. The driver has not received any packets from the server.
Le serveur est arrêté, donc le pilote ne reçoit aucune réponse sur le port 3306.

## Question 6 : dépendance mysql-connector-j retirée
Erreur : No suitable driver found for jdbc:mysql://localhost:3306/isepcash?allowPublicKeyRetrieval=true&useSSL=false
Sans la dépendance, le pilote n'est pas dans le classpath : DriverManager ne trouve aucun pilote capable de traiter une URL jdbc:mysql:. Le code compile (il n'utilise que java.sql), mais la connexion échoue à l'exécution.

## Question 7 : mot de passe sur GitHub
Un dépôt public est lisible par tous, et Git garde tout l'historique : même supprimé plus tard, le mot de passe reste récupérable dans les anciens commits. Des robots cherchent en permanence des identifiants sur GitHub, et un mot de passe réutilisé ailleurs mettrait d'autres comptes en danger.

## Question 8 : DROP TABLE IF EXISTS
Il supprime la table si elle existe pour repartir d'un état propre. Sans lui, au deuxième lancement le CREATE TABLE échoue car la table compte existe déjà (« Table 'compte' already exists »).

## Question 9 : executeQuery
SHOW COLUMNS renvoie des lignes (un ResultSet), donc on utilise executeQuery. executeUpdate sert aux requêtes qui modifient (CREATE, INSERT, UPDATE, DELETE) et renvoie seulement le nombre de lignes touchées.
## Question 10 : doublon
Exception : java.sql.SQLIntegrityConstraintViolationException: Duplicate entry '771234567' for key 'PRIMARY'
Le numéro est la clé primaire : MySQL refuse deux lignes avec la même valeur.

## Question 11 : apostrophe dans le titulaire
(Collez ici le message d'erreur obtenu.)
L'apostrophe de N'Diaye termine la chaîne SQL trop tôt, la requête devient invalide. Cela ouvre aussi la porte à l'injection SQL. Les requêtes préparées (TP suivant) règlent le problème.Erreur : You have an error in your SQL syntax; check the manual that corresponds to your MariaDB server version for the right syntax to use near 'Diaye', 'STD', 0)' at line 1
## Question 12 : getString sans next()
Le curseur est placé avant la première ligne : getString lève une SQLException (« Illegal operation on empty result set »).

## Question 13 : if (rs.next()) dans trouver
Le numéro est clé primaire : au plus une ligne, donc un if suffit, sans while.

## Question 14 : SUM en SQL
La base calcule la somme sur place et renvoie un seul résultat, sans transférer toutes les lignes : plus rapide et moins de mémoire.## Question 15 : solde = solde + montant
La modification se fait en une seule opération côté base, de façon atomique. Lire puis écrire en Java risque d'écraser un dépôt fait entre-temps par un autre client, et demande deux requêtes.

## Question 16 : UPDATE sans WHERE
bonusParType aurait modifié tous les comptes, tous types confondus. On l'aurait remarqué dans la valeur renvoyée : 5 lignes au lieu de 2.

## Question 17 : DELETE, TRUNCATE, DROP
DELETE FROM compte supprime des lignes (toutes ou celles du WHERE), la table et sa structure restent. TRUNCATE TABLE vide toute la table d'un coup, sans condition. DROP TABLE supprime la table elle-même, structure comprise.

## Question 18 : requête prudente
Avant un DELETE avec un WHERE compliqué, on exécute d'abord un SELECT avec le même WHERE pour voir quelles lignes seraient supprimées.