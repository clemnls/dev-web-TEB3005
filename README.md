# dev-web-TEB3005

### Configuration

Création du fichier .env à la racine du projet *ex* :

`POSTGRES_DB=postgress`
`POSTGRES_USER=myuser`
`POSTGRES_PASSWORD=secret`
`POSTGRES_PORT=5433`

### Démarrage

Démarrer PostgreSQL :
`docker compose up -d`

Démarrer le serveur web :
Run `MainApp`

L'application est accessible à l'adresse suivante : [localhost:8082/app](http://localhost:8082/app)

### Gradle

Le projet utilise le Gradle Wrapper, vous pouvez le compiler avec :

Sur Windows :
`gradlew.bat build`

Sur Linux ou macOS
`./gradlew build`