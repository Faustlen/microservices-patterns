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
    
    - **API Gateway**: `localhost:8080`
    - **Order Service**: `order-service:8081`
    - **Payment Service**: `payment-service:8082`
    - **Shipping Service**: `shipping-service:8083`

### Паттерны

В проекте применены следующие паттерны:

- API Gateway
- Retry
- Circuit Breaker
- Stateless Services
- Имитация Async Processing
### Тестирование

1. **Создание заказа (Order > Payment > Shipping)**

`curl -X POST "http://localhost:8080/orders?orderId={string}"`

Ответ при корректной работе:

`Order {string} processed. Order {string} has been paid`

Ответ при сбое:

`Order {string} processed. Payment failed for order {string}`

2. **Проверка доставки**

`curl -X GET "http://localhost:8080/shipping/process/{string}"`

Ответ сразу:

`Shipping initiated for order {string}`

Через 2 секунды в логах Shipping Service:

`Shipment completed for order {string}`

