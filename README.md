# Tennis Scoreboard

A simple Tennis Scoreboard web application built with Java (Servlets), Thymeleaf, and Hibernate, packaged as a WAR and deployed on Tomcat.

## Requirements

* Docker
* Docker Compose (optional, but recommended)

## Run with Docker Compose

1. Build and start the application:

   ```bash
   docker compose up --build
   ```

2. Open in browser:

    * [http://localhost:8080](http://localhost:8080)

3. Stop the application:

   ```bash
   docker compose down
   ```

## Run with Docker (without Compose)

1. Build the image:

   ```bash
   docker build -t tennis-scoreboard .
   ```

2. Run the container:

   ```bash
   docker run --rm -p 8080:8080 --name tennis-scoreboard-container tennis-scoreboard
   ```

3. Open in browser:

    * [http://localhost:8080](http://localhost:8080)

## Notes

* The Docker build uses a multi-stage approach:

    * Maven (Temurin JDK 25) builds the WAR (`mvn clean package -DskipTests`)
    * Tomcat 10.1 (Temurin JDK 25) runs the application as `ROOT.war` on port `8080`
