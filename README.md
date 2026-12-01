# dev-web-TEB3005

### Configuration

Création du fichier `.env` à la racine du projet *ex* :

```dotenv
POSTGRES_DB=postgress
POSTGRES_USER=myuser
POSTGRES_PASSWORD=secret
POSTGRES_PORT=5433
PWD_CERTIFICAT=mypassword
```

### Démarrage

Démarrer PostgreSQL :
`docker compose up -d`

Démarrer le serveur web :
Run `MainApp`

L'application est accessible à l'adresse suivante : [https://localhost:8443/?lang=en](https://localhost:8443/?lang=en)

### Gradle

Le projet utilise le Gradle Wrapper, vous pouvez le compiler avec :

Sur Windows :
`gradlew.bat build`

Sur Linux ou macOS
`./gradlew build`