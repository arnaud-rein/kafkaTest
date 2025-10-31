    # ===========================
# Étape 1 : Build Maven
# ===========================
FROM maven:3.9.6-eclipse-temurin-21 AS builder
WORKDIR /app

# Copier le pom.xml et pré-télécharger les dépendances Maven
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copier le code source
COPY src ./src

# Compiler le projet
RUN mvn clean package -DskipTests

# ===========================
# Étape 2 : Image finale
# ===========================
FROM eclipse-temurin:21-jdk
WORKDIR /app

# Copier le JAR depuis l’étape de build
COPY --from=builder /app/target/*.jar app.jar

# Exposer le port HTTP
EXPOSE 8080

# Démarrer l’application
ENTRYPOINT ["java", "-jar", "app.jar"]
