# Use Eclipse Temurin 21 as base image
FROM eclipse-temurin:21-jre

WORKDIR /app
COPY target/notification-service-*.jar app.jar
EXPOSE 8085
ENTRYPOINT ["java", "-jar", "app.jar"] 