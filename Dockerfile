# Використовуємо образ з Java 21
FROM eclipse-temurin:21-jdk-alpine

# Робоча папка всередині контейнера
WORKDIR /app

# Копіюємо згенерований jar-файл у контейнер
COPY build/libs/*.jar app.jar

# Команда для запуску додатка
ENTRYPOINT ["java", "-jar", "app.jar"]