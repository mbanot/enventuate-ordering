# Use Eclipse Temurin 21 as base image
FROM eclipse-temurin:21-jre

WORKDIR /app
COPY target/shipping-service-*.jar app.jar
EXPOSE 8084
ENTRYPOINT ["java", "-jar", "app.jar"] 