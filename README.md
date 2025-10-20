# Kaiburr Assessment - Task 1: Java REST API

This project is a Java Spring Boot application that provides a REST API for managing "task" objects. It uses a MongoDB database for storage.

---

## Prerequisites

* Java 17 or newer
* Apache Maven
* MongoDB running locally on `localhost:27017`

---

## How to Run the Application

1.  Clone the repository.
2.  Open the project in your IDE.
3.  Run the `DemoApplication.java` file to start the server. The application will be available on `http://localhost:8080`.

---
## Task objects stored in MongoDB database.
<img width="1366" height="768" alt="image" src="https://github.com/user-attachments/assets/7b1bdcbf-821e-4fd8-bb30-1e0421989679" />


## API Endpoints and Testing

Here are the available endpoints and screenshots of them being tested with Postman.

### 1. Create a Task

* **Method:** `PUT`
* **URL:** `http://localhost:8080/tasks`
* **Body:**
    ```json
    {
        "id": "101",
        "name": "First Test Task",
        "owner": "Srinidhi",
        "command": "echo 'Hello World'"
    }
    ```
* **Response:**
  <img width="1366" height="768" alt="image" src="https://github.com/user-attachments/assets/bd745bc7-087d-4a35-97df-af31a88c1be0" />


### 2. Get All Tasks

* **Method:** `GET`
* **URL:** `http://localhost:8080/tasks`
* **Response:**
  <img width="1366" height="768" alt="image" src="https://github.com/user-attachments/assets/222c708c-5b14-440b-98ca-36154bd3441c" />


### 3. Get Task by ID

* **Method:** `GET`
* **URL:** `http://localhost:8080/tasks/101`
* **Response:**
  <img width="1366" height="768" alt="image" src="https://github.com/user-attachments/assets/5df6a535-a7f8-46be-aa3a-617cc2a7fef3" />


### 4. Find Tasks by Name

* **Method:** `GET`
* **URL:** `http://localhost:8080/tasks/findByName/First`
* **Response:**
  <img width="1366" height="768" alt="image" src="https://github.com/user-attachments/assets/6ee7e0f7-70ec-44c6-9ea9-df725d58bb35" />


### 5. Delete a Task

* **Method:** `DELETE`
* **URL:** `http://localhost:8080/tasks/101`
* **Response:**
  <img width="1366" height="768" alt="image" src="https://github.com/user-attachments/assets/0038f022-9d55-4630-a148-ddf2c63cdb5e" />
