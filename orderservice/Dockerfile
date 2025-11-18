FROM openjdk:17.0.1-jdk-slim
WORKDIR /app
COPY /build/libs/orderservice-0.0.1-SNAPSHOT.jar /app/order-service.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "order-service.jar"]
