FROM openjdk:17.0.1-jdk-slim
WORKDIR /app
COPY /build/libs/paymentservice-0.0.1-SNAPSHOT.jar /app/payment-service.jar
EXPOSE 8082
ENTRYPOINT ["java", "-jar", "payment-service.jar"]
