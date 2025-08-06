# Spring Boot Product Management App



A simple **Spring Boot web application** for managing products with secure user authentication.  

This project demonstrates CRUD operations, Spring Security, MySQL integration, and Thymeleaf-based frontend.  

Perfect for showcasing **Java Spring Boot full-stack skills** on your resume.



---



## Features



- **User Authentication** – Signup and Login using Spring Security with BCrypt password encryption  

- **Product Management** – Create, Read, Update, and Delete products  

- **User-Specific Data** – Each product belongs only to its logged-in owner  

- **Validation** – Uses Bean Validation for input fields  

- **Frontend** – Thymeleaf templates styled with Bootstrap 5  

- **Database** – MySQL integrated via Spring Data JPA  



---



## Tech Stack



- **Backend:** Java 17, Spring Boot 3.x  

- **Security:** Spring Security (with BCrypt)  

- **Database:** MySQL 8, Spring Data JPA (Hibernate)  

- **Frontend:** Thymeleaf, Bootstrap 5  

- **Build Tool:** Maven  



---



## Prerequisites



- Java 17 or higher  

- Maven  

- MySQL database  

- Git installed  



---



## Setup Instructions



1. **Clone the repository**



    ```bash

    git clone https://github.com/Aakhibkhan/SpringBootProductManagementApp.git

    cd SpringBootProductManagementApp

    ```



2. **Update database credentials** in `src/main/resources/application.properties`



    ```properties

    spring.datasource.username=YOUR_DB_USERNAME

    spring.datasource.password=YOUR_DB_PASSWORD

    ```



3. **Build and run the application**



    ```bash

    mvn clean install

    mvn spring-boot:run

    ```



4. **Access the application**



    Open your browser and go to:



    ```

    http://localhost:8080

    ```



---



## Usage



- Sign up to create a new user account  

- Log in using your credentials  

- Add, edit, or delete your products  

- Logout securely  



---



## Project Structure



src/
├── main/
│ ├── java/com/example/
│ │ ├── controller/ # Web Controllers
│ │ ├── entity/ # JPA Entities
│ │ ├── repo/ # Spring Data Repositories
│ │ ├── service/ # Business Services
│ ├── resources/
│ │ ├── templates/ # Thymeleaf templates (HTML)
│ │ ├── static/ # Static assets (CSS, JS, images)
│ │ └── application.properties
└── test/ # Unit tests (optional)


---



## Contribution



This is a portfolio project built for learning and job applications.  

Feel free to fork and improve it for your own use.



---



## License



This project is licensed under the MIT License.

