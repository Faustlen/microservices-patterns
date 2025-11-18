FROM openjdk:17.0.1-jdk-slim
WORKDIR /app
COPY /build/libs/apigateway-0.0.1-SNAPSHOT.jar /app/api-gateway.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "api-gateway.jar"]
