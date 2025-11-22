# Start with a base image containing Java runtime
FROM openjdk:22-jdk-slim

# Maintainer
LABEL "org.opencontainers.image.authors"="aya.com"

# Installer git et curl
RUN apt-get update && apt-get install -y git curl && rm -rf /var/lib/apt/lists/*

# Ajouter le jar
COPY target/configserver-0.0.1-SNAPSHOT.jar configserver-0.0.1-SNAPSHOT.jar

# Exécuter l'application
ENTRYPOINT ["java", "-jar", "configserver-0.0.1-SNAPSHOT.jar"]