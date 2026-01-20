# Dockerfile
FROM eclipse-temurin:17-jdk
WORKDIR /app
COPY target/library-backend.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
