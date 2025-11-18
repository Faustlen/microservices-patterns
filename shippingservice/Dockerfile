FROM openjdk:17.0.1-jdk-slim
WORKDIR /app
COPY /build/libs/shippingservice-0.0.1-SNAPSHOT.jar /app/shipping-service.jar
EXPOSE 8083
ENTRYPOINT ["java", "-jar", "shipping-service.jar"]
