# Step 1: Use an official JDK runtime as a parent image
FROM eclipse-temurin:17-jre-alpine

VOLUME /tmp
ARG JAR_FILE=target/*.jar
# Step 2: Set the working directory inside the container
WORKDIR /app

# Step 3: Copy the compiled jar file into the container
COPY ${JAR_FILE} app.jar

# Step 4: Run the jar file
ENTRYPOINT ["java", "-jar", "app.jar"]