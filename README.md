# QA Automation – API Testing Project

## Overview

This project is a QA Automation project focused on REST API testing.

It demonstrates how to design, implement and execute automated API tests using Java and common QA tools.

The project focuses on:

- API test automation best practices
- Clean and maintainable test structure
- Data-driven testing
- Positive and negative test scenarios
- Test data management and cleanup
- Continuous Integration with Jenkins

## Tested API

The project uses a local REST API powered by [json-server](https://github.com/typicode/json-server), running inside a
Docker container.

The API manages posts stored in a local `db.json` file.

Example endpoints:

- `GET /posts` – Retrieve all posts
- `GET /posts/{id}` – Retrieve a specific post
- `POST /posts` – Create a post
- Update and delete operations on posts

## Tech Stack

- Java 17
- Maven
- JUnit 5
- REST Assured
- Jackson – JSON serialization and deserialization
- Docker and Docker Compose
- Jenkins – Continuous Integration
- SLF4J / Logback – Logging

## Project Structure

```text
.
├── Jenkinsfile
├── docker-compose.yml
├── db.json
├── pom.xml
└── src
    └── test
        ├── java
        │   ├── tests
        │   │   ├── CreatePostTest.java
        │   │   ├── CreateAndRetrievePostTest.java
        │   │   ├── DeletePostTest.java
        │   │   ├── GetPostsTest.java
        │   │   ├── GetInvalidPostTest.java
        │   │   └── UpdatePostTest.java
        │   ├── config
        │   │   └── ApiConfig.java
        │   ├── model
        │   │  └── Post.java
        │   └── utils
        │       ├── PostTestUtils.java
        │       └── TestDataUtils.java
        └── resources
            ├── logback-test.xml
            └── testdata
                └── posts.json
```

## Test Coverage

The project includes automated tests covering:

- API availability and HTTP status codes
- Retrieving all posts
- Retrieving a post by ID
- Creating posts
- Creating and retrieving a post
- Updating posts
- Deleting posts
- Invalid and non-existing resource IDs
- Response body validation
- Data-driven tests using JSON test data
- Test data cleanup

## Running the Tests Locally

### Prerequisites

Make sure the following tools are installed:

- Java 17
- Maven
- Docker Desktop

### 1. Start the API

From the project root directory, run:

```bash
docker compose up -d
```

The API will be available at:

`http://localhost:3000/posts`

### 2. Run the automated tests

```bash
mvn clean test
```

### 3. Stop the API

After the tests have finished:

```bash
docker compose down
```

## Continuous Integration with Jenkins

The project includes a Jenkins pipeline defined in the `Jenkinsfile`.

The pipeline automatically performs the following steps:

1. Checks out the source code from Git.
2. Starts the local API using Docker Compose.
3. Executes the automated tests using Maven.
4. Publishes test results in Jenkins using JUnit reports.
5. Stops the Docker container after execution.

The pipeline also detects test failures and marks the Jenkins build accordingly.

## Test Data

- `db.json` contains the initial data used by the local API.
- `posts.json` contains test data used for data-driven test execution.

This separation keeps API data and automated test inputs organized.