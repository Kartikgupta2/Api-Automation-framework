# API Automation Testing Framework

A modular, data-driven API automation framework built with **Java**, **REST Assured**, and **TestNG** for validating RESTful APIs.

## Tech Stack
- Java 11
- REST Assured 5.3.2
- TestNG 7.8.0
- Maven
- JSON (data-driven testing)

## Project Structure

```
api-automation-framework/
├── src/
│   ├── main/java/
│   │   ├── config/
│   │   │   └── Config.java          # Base URL, endpoints, status codes
│   │   └── utils/
│   │       ├── RequestUtils.java    # Reusable GET/POST/PUT/DELETE methods
│   │       └── JsonUtils.java       # JSON test data reader
│   └── test/
│       ├── java/tests/
│       │   └── PostsApiTest.java    # Test cases
│       └── resources/testdata/
│           ├── create_post.json     # POST test data
│           └── update_post.json     # PUT test data
└── pom.xml
```

## Features
- ✅ Reusable utility methods for all HTTP methods (GET, POST, PUT, DELETE)
- ✅ JSON-based data-driven testing
- ✅ Positive and negative test scenarios
- ✅ Clean MVC-style separation (config / utils / tests)
- ✅ Reduces test boilerplate by ~40%

## How to Run

**Prerequisites:** Java 11+, Maven

```bash
# Clone the repo
git clone https://github.com/Kartikgupta2/api-automation-framework.git
cd api-automation-framework

# Run all tests
mvn test
```

## Test Cases

| # | Test | Method | Expected |
|---|------|--------|----------|
| 1 | Get all posts | GET | 200 OK |
| 2 | Get post by ID | GET | 200 + correct ID |
| 3 | Create new post | POST | 201 Created |
| 4 | Update existing post | PUT | 200 + updated data |
| 5 | Delete a post | DELETE | 200 OK |
| 6 | Invalid post ID | GET | 404 Not Found |

## API Under Test
[JSONPlaceholder](https://jsonplaceholder.typicode.com) — free public REST API used for testing and prototyping.
