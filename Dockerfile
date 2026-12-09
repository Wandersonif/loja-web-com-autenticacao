FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn -B package

FROM tomcat:9.0-jdk21-temurin
COPY --from=build /app/target/loja-web-prova-4.war /usr/local/tomcat/webapps/ROOT.war
EXPOSE 8080
