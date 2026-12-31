# Invoice API

[![Invoice API](https://github.com/Yeswant0106/2400030418-FSAD-SKILL-EXAM/actions/workflows/ci.yml/badge.svg?branch=main)](https://github.com/Yeswant0106/2400030418-FSAD-SKILL-EXAM/actions/workflows/ci.yml)

Invoice management exercise using Spring Boot and MySQL.

## Run locally

Use Maven and a JDK compatible with the [POM](fsadexam/pom.xml). Configure a local MySQL database using SPRING_DATASOURCE_URL, SPRING_DATASOURCE_USERNAME and DB_PASSWORD in your environment.

~~~sh
cd fsadexam
mvn spring-boot:run
~~~

## Routes

- POST /invoice/add
- GET /invoice/all
