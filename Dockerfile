# --- Build stage ---
FROM maven:3.9.9-eclipse-temurin-17-alpine AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn -B package -DskipTests

# --- Runtime stage ---
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=build /app/target/MunicipalSystem-*.war app.war

# Default to embedded H2 demo DB so the container runs standalone (e.g. Render free tier)
ENV SPRING_PROFILES_ACTIVE=h2
ENV APP_OPEN_BROWSER=false
ENV PORT=9124
EXPOSE 9124

ENTRYPOINT ["java", \
  "-Djava.awt.headless=true", \
  "-XX:+UseSerialGC", \
  "-Xms128m", \
  "-Xmx256m", \
  "-XX:MaxMetaspaceSize=128m", \
  "-Xss256k", \
  "-jar", "app.war"]
