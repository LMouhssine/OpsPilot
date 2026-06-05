FROM maven:3.9-eclipse-temurin-21 AS build

WORKDIR /workspace
COPY pom.xml .
RUN mvn -B -ntp dependency:go-offline
COPY src ./src
RUN mvn -B -ntp package -DskipTests

FROM eclipse-temurin:21-jre

WORKDIR /app
RUN apt-get update \
    && apt-get install -y --no-install-recommends wget \
    && rm -rf /var/lib/apt/lists/*
RUN addgroup --system opspilot && adduser --system --ingroup opspilot opspilot
COPY --from=build /workspace/target/opspilot-backend-*.jar /app/opspilot-backend.jar
USER opspilot

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/opspilot-backend.jar"]
