# Запуск локально через Docker Compose

1. Собрать артефакты для сервисов при помощи скрипта /scripts/build-all-services.sh или вручную:
    ``` bash
    cd apigateway
    ./gradlew clean build -x test

    cd ../orderservice
    ./gradlew clean build -x test

    cd ../paymentservice
    ./gradlew clean build -x test
    
    cd ../shippingservice
    ./gradlew clean build -x test
    ```

2. Создать Docker-образы при помощи скрипта /scripts/build-all-docker.sh или вручную:
    ``` bash
    cd apigateway
    docker build -t api-gateway .
    
    cd ../orderservice
    docker build -t order-service .
    
    cd ../paymentservice
    docker build -t payment-service .
    
    cd ../shippingservice
    docker build -t shipping-service .
    ```

3. Поднять инфраструктуру и сервисы:
    ``` bash
    docker-compose up
    ```
    
4. Доступные сервисы:
    
    - **Postgres**: `localhost:5432` (логин/пароль: admin/123)
    - **Kafka UI**: `localhost:8081`
    - **CoreCRM**: `localhost:8080`