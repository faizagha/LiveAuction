# --- Stage 1: Build the entire project ---
FROM eclipse-temurin:21-jdk-jammy as builder

WORKDIR /app

# Copy EVERYTHING from our context into the container.
# The .dockerignore file will prevent junk (like build folders) from being copied.
COPY . .

# Build the entire project. Gradle will find all the sub-modules.
RUN chmod +x ./gradlew && ./gradlew build -x test


# --- Stage 2: Create the final image for a SPECIFIC service ---
FROM eclipse-temurin:21-jre-jammy

WORKDIR /app

# This ARG tells Docker which service's JAR to look for.
ARG SERVICE_NAME

# Copy only the specific JAR we need from the builder stage
COPY --from=builder /app/${SERVICE_NAME}/build/libs/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]