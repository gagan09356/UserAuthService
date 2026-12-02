# UserAuthrization

Spring Boot auth service that registers and authenticates users with email and password, then issues a JWT for protected APIs.

## What it does

- **Register** — `POST /auth/register` with email and password to create a user
- **Login** — `POST /auth/login` with email and password; returns a JWT on success
- **Protected routes** — send `Authorization: Bearer <token>`; the JWT filter validates the token before allowing access (for example `GET /user/me`, `GET /user/validate`)

Requires Java 17, Maven, MySQL, and environment variables `DB_PASS` and `JWT_SECRET`.

## Build

```bash
./mvnw clean package -DskipTests
```

The runnable JAR is created at:

```text
target/UserAuthrization-0.0.1-SNAPSHOT.jar
```

Run locally (default profile):

```bash
export DB_PASS=<your-db-password>
export JWT_SECRET=<your-jwt-secret>
./mvnw spring-boot:run
```

For production settings (RDS, etc.):

```bash
export DB_PASS=<your-db-password>
export JWT_SECRET=<your-jwt-secret>
java -jar target/UserAuthrization-0.0.1-SNAPSHOT.jar --spring.profiles.active=prod
```

## Deploy on AWS Elastic Beanstalk

for deployment on AWS beanstalk we need to make a zip of generated jar with .ebestensions folder so, do that from terminal and use below command

```bash
zip -r deployment.zip . -x "*.DS_Store" -x "__MACOSX/*" -x "*/.__*" -x "**/._*"
```

1. Build the JAR (`./mvnw clean package -DskipTests`).
2. Create `deployment.zip` with the command above so the package includes the JAR and the `.ebextensions` folder.
3. Upload `deployment.zip` to your Elastic Beanstalk Java environment.
4. Set environment properties on Beanstalk for `DB_PASS`, `JWT_SECRET`, and `SPRING_PROFILES_ACTIVE=prod` as needed.
