# Lightweight Java 17 runtime image
FROM eclipse-temurin:17-jre-alpine

# Maintainer metadata
LABEL maintainer="nrodavia@mymail.mapua.edu.ph"

# Application working directory inside container
WORKDIR /opt/app

# Expose the producer service port
EXPOSE 9080

# Copy the built consumer JAR
COPY target/producer-1.0-SNAPSHOT.jar /opt/app/producer.jar

# Run the producer module
ENTRYPOINT ["java", "-jar", "producer.jar"]
