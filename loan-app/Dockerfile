# Use Maven to build
FROM eclipse-temurin:17-jdk as build
WORKDIR /workspace
COPY pom.xml mvnw
COPY .mvn .mvn
COPY src src
RUN mvn -B -DskipTests package


# Run stage
FROM eclipse-temurin:17-jre
WORKDIR /app
ARG JAR_FILE=target/loan-app-1.0.0.jar
COPY --from=build /workspace/${JAR_FILE} app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","/app/app.jar"]