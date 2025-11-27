# Use Eclipse Temurin 21 as base image
FROM eclipse-temurin:21-jre

WORKDIR /app
COPY target/payment-service-*.jar app.jar
EXPOSE 8083
ENTRYPOINT ["java", "-jar", "app.jar"] 