# Physique-Tracker-Fullstack
Fullstack version of my Physique Tracker

# 🏋️‍♂️ Physique Tracker

A full-stack Java Spring Boot web application designed to track and visualize body measurement progress over time.  
Users can log their daily body stats (weight, chest, waist, limbs, etc.), view trend charts, and manage historical entries — all through a clean and responsive interface.

---

## 🚀 Features

- 📅 Add and display daily physique entries
- 📊 Interactive charts for weight and measurements (powered by Chart.js)
- 🧮 Automatic average calculations for arms and legs
- 🗑️ Delete outdated entries
- 🎨 Modern UI with CSS styling and visual depth
- 💾 Persistent data storage using Spring Data JPA and an embedded database

---

## 🧰 Tech Stack

| Layer | Technology |
|-------|-------------|
| Backend | Java 17, Spring Boot |
| Frontend | Thymeleaf, HTML5, CSS3, Chart.js |
| Database | H2 (default) or MySQL (optional) |
| Build Tool | Maven |
| IDE | IntelliJ IDEA or Eclipse |

---
PhysiqueTracker/
├── src/
│ ├── main/
│ │ ├── java/com/CoryG118/PhysiqueTrackerFullstack/
│ │ │ ├── HomeController.java
│ │ │ ├── PhysiqueEntry.java
│ │ │ ├── PhysiqueEntryRepository.java
│ │ │ └── PhysiqueTrackerFullstackApplication.java
│ │ ├── resources/
│ │ │ ├── templates/
│ │ │ │ ├── index.html
│ │ │ │ └── entries.html
│ │ │ ├── static/
│ │ │ │ └── style.css
│ │ │ └── application.properties
├── pom.xml
└── README.md

## ⚙️ Installation and Setup Guide

Follow these steps to run the project locally:

### 1. Prerequisites
Make sure you have the following installed:
- **Java JDK 17+**
- **Apache Maven**
- **An IDE** (IntelliJ IDEA recommended for best compatibility)

---

### 2. Clone the Repository
Open your terminal or command prompt and run:
```bash
git clone https://github.com/<your-username>/PhysiqueTracker.git
cd PhysiqueTracker

3. Open the Project in Your IDE
🧠 IntelliJ IDEA (Recommended)

Open IntelliJ IDEA.

Select File → Open..., and choose the cloned PhysiqueTracker folder.

IntelliJ will automatically detect and import it as a Maven project.

Wait for dependencies to download (pom.xml handles them automatically).

🧩 Eclipse (Alternative)

Open Eclipse.

Go to File → Import → Existing Maven Projects.

Browse to the cloned folder and finish the import.

4. Configure the Database

By default, the app uses an in-memory H2 Database.
No setup is required, but you can access the H2 console at:

http://localhost:8080/h2-console

JDBC URL: jdbc:h2:mem:testdb
Username: sa
Password:

If you prefer to use MySQL, add this to application.properties:

spring.datasource.url=jdbc:mysql://localhost:3306/physique_db
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update

5. Run the Application

In IntelliJ or Eclipse:

Run PhysiqueTrackerFullstackApplication.java
(It’s your main class with the @SpringBootApplication annotation.)

Or via command line:

mvn spring-boot:run


Once running, visit:

http://localhost:8080/

6. Using the App

Add your daily measurements in the form section.

View your progress through dynamic weight and measurement charts.

Click “More…” to view or delete entries in the full data table.

Enjoy a clean, modern dashboard that tracks your physical progress!



🧑‍💻 Author

Cory Graham
Software Engineering Student | Back-End Developer
📫 www.linkedin.com/in/cory-graham-078b76306

## 🖥️ Project Structure
