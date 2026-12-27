FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
RUN echo '<settings><mirrors><mirror><id>google</id><mirrorOf>central</mirrorOf><url>https://maven-central.storage-download.googleapis.com/maven2/</url></mirror></mirrors></settings>' > /tmp/settings.xml
COPY pom.xml .
COPY src ./src
RUN mvn -s /tmp/settings.xml clean package -DskipTests

FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
ENTRYPOINT ["java","-XX:MaxRAMPercentage=70","-jar","app.jar"]