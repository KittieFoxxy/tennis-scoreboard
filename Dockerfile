FROM maven:3.9.12-eclipse-temurin-25 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

FROM tomcat:10.1-jdk25-temurin
WORKDIR /usr/local/tomcat

RUN rm -rf webapps/*

COPY --from=build /app/target/scoreboard.war webapps/ROOT.war

EXPOSE 8080
CMD ["catalina.sh", "run"]
