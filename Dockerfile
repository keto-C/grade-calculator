FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn -B package

FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/target/grade-calculator-1.0.jar app.jar
EXPOSE 8080
CMD ["java", "-cp", "app.jar", "org.example.WebApp"]