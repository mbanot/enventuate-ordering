# Use Eclipse Temurin 21 as base image
FROM eclipse-temurin:21-jre

WORKDIR /app
COPY target/inventory-service-*.jar app.jar
EXPOSE 8082
ENTRYPOINT ["java", "-jar", "app.jar"] 