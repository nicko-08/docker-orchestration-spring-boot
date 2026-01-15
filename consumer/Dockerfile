# Lightweight Java 17 runtime image
FROM eclipse-temurin:17-jre-alpine

# Maintainer metadata
LABEL maintainer="nrodavia@mymail.mapua.edu.ph"

# Application working directory inside container
WORKDIR /opt/app

# Expose the consumer service port
EXPOSE 8080

# Copy the built consumer JAR
COPY target/consumer-1.0-SNAPSHOT.jar /opt/app/consumer.jar

# Run the consumer module
ENTRYPOINT ["java", "-jar", "consumer.jar"]
