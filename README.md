Лабораторная работа №3
Service Discovery и API Gateway в микросервисной архитектуре

Выполнил: Прощаев Михаил Юрьевич
Группа: 6231-020402D

🎯 Цель работы

Освоить настройку Service Discovery с помощью Eureka и маршрутизацию запросов через API Gateway в микросервисной архитектуре.

📦 Технологии
Spring Boot 3.3.3, Spring Cloud Gateway, Netflix Eureka Server, Feign Client, PostgreSQL, Docker, Flyway, IntelliJ IDEA

📂 Структура проекта

- laba3/
  - api-gateway/
    - src/
      - main/
        - java/
        - resources/
      - test/
    - pom.xml
    - .gitignore
  - company-service/
    - src/
      - main/
        - java/
        - resources/
      - test/
    - pom.xml
  - config-server/
    - src/
      - main/
        - java/
        - resources/
      - test/
    - pom.xml
    - .env
  - eureka-server/
    - src/
      - main/
        - java/
        - resources/
      - test/
    - pom.xml

🏗️ Архитектура системы
Клиент → API Gateway (8082) → Eureka Server (8081)
│
├──→ User Service (8090)
└──→ Company Service (8089)

⚙️ Конфигурация сервисов
🔍 Eureka Server (порт 8081)
Служба обнаружения микросервисов
Регистрирует все сервисы автоматически

🌐 API Gateway (порт 8082)
Маршрутизация:
/user/** → перенаправляется в user-service
/company/** → перенаправляется в company-service

🏢 Company Service (порт 8089)
Управление компаниями
Feign Client для взаимодействия с user-service

👥 User Service (порт 8090)
Управление пользователями
Feign Client для взаимодействия с company-service


📌 Примеры API запросов

1. Проверить что что в Eureka сервисы зарегистрированы 
В браузере: http://localhost:8081 

2. Создание компании
   POST: http://localhost:8082/company/create-company
   Тело(json): {
   "name": "Рога и копыта",
   "ogrn": "123456789210",
   "activityDescription": "Скотовотческая деятельность",
   "chiefId": null
   }  

3. Создание пользователя
   POST: http://localhost:8082/user/create-user 
   Тело (JSON): {
   "name": "Олег Сыров",
   "email": "sirov@mail.ru",
   "login": "sirov",
   "password": "qwerty123",
   "enabled": true,
   "companyId": 2
   }  

4. Обновление компании с назначением руководителя
   PATCH: http://localhost:8082/company/1/change-chief
   Тело: 1

(company-service через Feign Client обращается к user-service, 
чтобы проверить существование пользователя с ID=1 - и всё это через API Gateway)

5. Получение всех компаний
GET: http://localhost:8082/company/all

6. Получение всех пользователей
GET: http://localhost:8082/user/all

7. Проверка существования компании
GET: http://localhost:8082/company/exists-by-id/1

8. Проверка существования пользователя
GET: http://localhost:8082/user/exists-by-id/1

🚀 Запуск проекта через IntelliJ IDEA
Порядок запуска:
1. ConfigServer (порт 8888)
2. EurekaServer (порт 8081)
3. ApiGateway (порт 8082)
4. CompanyService (порт 8089)
5. UserService (порт 8090)

🚀  Запуск Docker 
docker-compose up -d

