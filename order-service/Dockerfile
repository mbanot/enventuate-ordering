# Use Eclipse Temurin 21 as base image
FROM eclipse-temurin:21-jre

# Set working directory
WORKDIR /app

# Copy the built jar (replace with actual jar name after build)
COPY target/order-service-*.jar app.jar

# Expose service port
EXPOSE 8081

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"] 