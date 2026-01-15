FROM eclipse-temurin:17-jre-alpine
LABEL maintainer="nrodavia@mymail.mapua.edu.ph"
WORKDIR /opt/app
EXPOSE 8080
COPY target/consumer-1.0-SNAPSHOT.jar /opt/app/consumer.jar
ENTRYPOINT ["java", "-jar", "consumer.jar"]
