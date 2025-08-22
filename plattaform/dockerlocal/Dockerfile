FROM openjdk:17-jdk-slim
WORKDIR /app

COPY target/*.jar app.jar
COPY src/main/resources/static /app/static

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
