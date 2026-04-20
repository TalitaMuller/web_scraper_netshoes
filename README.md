#  Web Scrapper - Spring Boot API

![Java](https://img.shields.io/badge/Java-17-blue?logo=java)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.3-brightgreen?logo=springboot)
![License](https://img.shields.io/badge/license-MIT-lightgrey)
![Docker](https://img.shields.io/badge/containerized-Docker-blue?logo=docker)
![Build](https://img.shields.io/badge/build-passing-brightgreen)

This is a REST API built with Spring Boot that performs web scraping on Netshoes product pages. Given a product URL as a query parameter, it returns JSON with the item's title, price, description, and image.

## Technologies used

- **Java 17**
- **Spring Boot 3.5.13**
- **Selenium WebDriver 4.18.1**
- **WebDriverManager 5.7.0**
- **Jsoup 1.18.1**
- **JUnit 5**
- **Maven**
- **Docker**

---

## Running with Docker

###  Requirements

- Docker installed and running (e.g., Docker Desktop)

### Steps

1. **Clone the repository:**
```
git clone https://github.com/TalitaMuller/web_scraper_netshoes.git
cd web_scraper_netshoes
```


2. **Build the Docker image:**
```
docker build -t web_scraper_netshoes 
```

3. **Run the container:**
```
docker run -p 8080:8080 web_scraper_netshoes
```

4. **Call the API endpoint:**

Open in your browser:
```
http://localhost:8080/api/v1/products/scrape?url=https://www.netshoes.com.br/p/tenis-asics-magic-speed-4-feminino-preto+azul-2FW-2961-118
```

### Example response
```json
{
  "title": "Tênis Asics Magic Speed 4 Feminino - Preto+Azul",
  "price": "R$ 593,99",
  "description": "Experimente o Tênis Asics Magic Speed 4 Feminino...",
  "imageUrl": "https://static.netshoes.com.br/produtos/..."
}
```

⚠️ The returned data depends on the current structure of the Netshoes product page. If it changes, the scraper logic may need to be updated.



##  Running tests
**Running tests inside Docker**

Assuming the Docker image is already built, run the tests with:
```
docker run --rm web_scraper_netshoes mvn test
```

**To run unit tests outside Docker, make sure you have the following installed locally:**

###  Requirements

- Java 17 (same as the project)
- Internet access (to download dependencies the first time)
- One of the following:
    - Maven installed globally
    - Or use the included Maven Wrapper (./mvnw)

###  How to run

If you have Maven installed:
```
mvn test
```
Or, using the Maven Wrapper:
```
./mvnw test
```

The test suite is located in:
```
src/test/java/br/edu/ifsul/academico/csti/web_scraper_netshoes/ProductModalTest.java
```

✅ The tests validate the Spring context and the product data model.

## Project structure

- ProductController: exposes the /api/v1/products/scrape endpoint
-	ProductService: handles scraping logic with Selenium and Jsoup
-	ProductModel: defines the product data structurel
-	ProductModelTest: unit tests for the data model
-	Dockerfile: configuration for the containerized environment


## Project Results

Below are the screenshots demonstrating the application's functionality and test validation:

#### 1. API Response Example
Example of data extraction returning the complete JSON for a Netshoes product.
![API Response](./docs/screenshots/01-api-response-example.png)

#### 2. Unit Tests Execution
Validation of the automated test suite showing a 100% success rate.
![Unit Tests](./docs/screenshots/02-unit-tests-passing.png)


#### 3. Selenium WebDriver Logs
Console logs demonstrating WebDriver orchestration for dynamic content capture.
![Selenium Logs](./docs/screenshots/03-selenium-webdriver-logs.png)

## Autor
Talita Müller Reis - Academic at IFSUL (Federal Institute of Education, Science and Technology) - undergraduate in Internet Systems Technology