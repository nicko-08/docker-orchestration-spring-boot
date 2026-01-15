FROM eclipse-temurin:17-jre-alpine
LABEL maintainer="nrodavia@mymail.mapua.edu.ph"
WORKDIR /opt/app
EXPOSE 9080
COPY target/producer-1.0-SNAPSHOT.jar /opt/app/producer.jar
ENTRYPOINT ["java", "-jar", "producer.jar"]
