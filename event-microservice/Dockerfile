# Start with a base image containing Java runtime
FROM openjdk:22-jdk-slim

# Information around who maintains the image
LABEL "org.opencontainers.image.authors"="aya.com"

# Installer curl pour le healthcheck
RUN apt-get update && apt-get install -y curl && rm -rf /var/lib/apt/lists/*

# Add the application's jar to the image
COPY target/event-microservice-0.0.1-SNAPSHOT.jar event-microservice-0.0.1-SNAPSHOT.jar

# Execute the application
ENTRYPOINT ["java", "-jar", "event-microservice-0.0.1-SNAPSHOT.jar"]