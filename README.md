# Spring Annotation Based Configuration

## 📌 Overview
This project demonstrates **Spring Core using annotation-based configuration**.
Spring beans are created using annotations like `@Component`, `@Autowired`,
`@Repository`, and `@ComponentScan` instead of XML configuration.

The Spring container is initialized using
`AnnotationConfigApplicationContext`.

---

## 🛠 Technologies Used
- Java
- Spring Framework (Core – Annotation Configuration)
- Eclipse IDE

---

## 📂 Project Structure
spring-annotation-based-configuration
├── src
│ ├── cs.bean
│ │ └── Student.java
│ ├── cs.repo
│ │ └── StudentRepository.java
│ ├── cs.config
│ │ └── AppConfig.java
│ └── cs.main
│ └── MainApp.java
├── lib
│ ├── spring-core.jar
│ ├── spring-beans.jar
│ ├── spring-context.jar
│ ├── spring-expression.jar
│ └── commons-logging.jar
├── screenshots
│ └── output.png
├── .classpath
├── .project
└── README.md


---

## ⚙️ Annotation Configuration Details
- `@Component` – marks a class as Spring Bean
- `@Autowired` – enables automatic dependency injection
- `@Repository` – DAO / Repository layer
- `@ComponentScan` – scans packages for annotated components
- `@Configuration` – defines configuration class
  
## 📸 Output Screenshot
![Application Output](screenshots/output1.png)

## 👨‍💻 Author
**Satyam Singh**  
Java Developer
