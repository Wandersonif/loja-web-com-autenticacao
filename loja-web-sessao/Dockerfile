FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn -q package

FROM tomcat:10.1-jdk21-temurin
COPY --from=build /app/target/loja-web-sessao.war /usr/local/tomcat/webapps/ROOT.war
EXPOSE 8080
