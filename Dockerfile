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


ENV SPRING_PROFILES_ACTIVE=h2
ENV APP_OPEN_BROWSER=false
ENV H2_CONSOLE_ENABLED=false
ENV SPRING_JPA_SHOW_SQL=false
ENV SERVER_TOMCAT_THREADS_MAX=20
ENV SERVER_SERVLET_JSP_INIT_PARAMETERS_DEVELOPMENT=false
ENV LAZY_INIT=true
ENV PORT=9124
EXPOSE 9124


ENTRYPOINT ["java", "-Djava.awt.headless=true", "-XX:+UseSerialGC", "-XX:TieredStopAtLevel=1", "-Xshare:auto", "-Xms128m", "-Xmx300m", "-XX:MaxMetaspaceSize=160m", "-XX:ReservedCodeCacheSize=48m", "-XX:MaxDirectMemorySize=32m", "-Xss256k", "-jar", "app.war"]
