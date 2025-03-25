# IBM SkillsBuild Application — Group 13

A web-based platform supporting learners through IBM SkillsBuild. It allows for user registration, personalized dashboards, course search, comments and ratings, and admin-level user and comment moderation.

## Table of Contents
1. [Project Overview](#project-overview)
2. [Features](#features)
3. [Tech Stack](#tech-stack)
4. [Installation & Setup](#installation--setup)
5. [Running the Application](#running-the-application)
6. [Project Structure](#project-structure)
7. [Contributing](#contributing)
8. [License](#license)

---

## Project Overview
This application is part of a group project for learning and applying Agile Scrum practices. Our primary goal is to provide a learner-friendly platform where users can:
- Browse and enroll in IBM SkillsBuild courses
- Track their learning achievements
- View course ratings and comments
- Manage personal profiles (including a custom profile picture)
- Access additional features such as an admin panel for user and content moderation



---

## Features
1. **User Registration & Authentication**
    - Users can sign up, log in, and securely manage their credentials.
    - Supports both standard login and GitHub OAuth2.

2. **Dashboard**
    - Displays a curated list of popular or available courses.
    - Allows searching by course title, category, or ID.
    - Users can add comments and ratings to courses.

3. **Profile Management**
    - Users can edit their name, bio, and preferred learning topic.
    - Option to upload a profile picture, stored as a BLOB in the database.

4. **Admin User Management**
    - Admins can view, create, edit, or delete user accounts.
    - Role-based authorization ensures only admins have elevated privileges.

5. **Admin Comment Moderation**
    - Admins can approve, reject, or delete user comments.
    - Helps maintain a constructive environment by filtering out inappropriate content.

6. **Forgot Password & Reset Flow**
    - Allows users to reset passwords via an email-based flow (under development or already implemented).
7. **Record Start and Record Completion**
    - Allows users record the number of courses they've completed and share their achievments to social media
    - Users can record the start time they begin a course
8. **Social Hub**
   - Allows users to make friends with other users and view user leaderboards to see who's done the most number of courses completed


---

## Tech Stack
- **Backend**: Spring Boot 3.4.x (Java 17)
- **Database**: MySQL (AWS Remote), H2 for local development/testing
- **Build Tool**: Gradle
- **Frontend**: Thymeleaf templates, HTML, CSS
- **Security**: Spring Security (includes OAuth2)
- **Logging**: Default Spring logging, with debug level on key packages

---

## Installation & Setup

1. **Clone this repository**:
   ```bash
   git clone <repository-url>
   cd <repository-folder>

## Check Java and Gradle Versions

- **Java 17** is required.
- Gradle is included with the project, but you can also install it manually if needed.

---

## Configure `application.properties`

- In `src/main/resources/application.properties`, set the `spring.datasource.url`, `spring.datasource.username`, and `spring.datasource.password` to match your local or remote MySQL settings.
- Ensure `spring.jpa.hibernate.ddl-auto` is set appropriately (e.g., `update` or `create`) for your environment.

---

## (Optional) Set Up H2 In-Memory DB for Local Testing

- Uncomment or configure the H2 dependencies in `build.gradle`.
- Adjust `application.properties` to use the H2 dialect if you prefer in-memory testing.

---

## Running the Application

### Build and Run with Gradle
    ./gradlew clean build
    ./gradlew bootRun

Check Java and Gradle Versions
Java 17 is required.

Gradle is included with the project, but you can also install it manually if needed.

Configure application.properties
In src/main/resources/application.properties, set the spring.datasource.url, spring.datasource.username, and spring.datasource.password to match your local or remote MySQL settings.

Ensure spring.jpa.hibernate.ddl-auto is set appropriately (e.g., update or create) for your environment.

(Optional) Set Up H2 In-Memory DB for Local Testing
Uncomment or configure the H2 dependencies in build.gradle.

Adjust application.properties to use the H2 dialect if you prefer in-memory testing.

Running the Application
Build and Run with Gradle
bash
Copy
Edit
./gradlew clean build
./gradlew bootRun
The application will start on port 8080 by default.

Access the Application
In your browser, go to:


Copy
Edit
http://localhost:8080
You should see the homepage or login screen.

Default Credentials (If applicable)
If you have set spring.security.user.name and spring.security.user.password in application.properties, use these credentials.


Otherwise, register a new user or use OAuth2 login with GitHub.

License
This project is developed for educational purposes within the IBM SkillsBuild initiative. Please see the LICENSE file if applicable.

If you have any questions, feel free to reach out via Issues or contact any member of Group 13.


