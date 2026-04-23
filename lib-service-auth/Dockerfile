
FROM openjdk:17-jdk

WORKDIR /app

COPY target/lib-service-auth-0.0.1-SNAPSHOT.jar /app/lib-service-auth-0.0.1-SNAPSHOT.jar

ENTRYPOINT ["java", "-jar", "/app/lib-service-auth-0.0.1-SNAPSHOT.jar"]

EXPOSE 8080