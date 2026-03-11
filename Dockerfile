FROM eclipse-temurin:21-jdk-alpine

MAINTAINER "ronnychamba96.gmail.com"

# Set the timezone environment variable
ENV TZ=America/Guayaquil

WORKDIR /app

COPY target/*.jar /app/ms-app.jar

# Comando para ejecutar el archivo JAR
ENTRYPOINT ["java", "-jar", "/app/ms-app.jar"]