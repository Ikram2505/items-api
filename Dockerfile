FROM eclipse-temurin:21-jdk

WORKDIR /app

COPY . .

RUN chmod +x mvnw && ./mvnw clean package

EXPOSE 8080

CMD ["java","-jar","ecom/itemsapi-0.0.1-SNAPSHOT.jar"]
