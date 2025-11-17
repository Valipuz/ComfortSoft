# Инструкция по запуску

Для запуска:
1. Распакуйте архив
2. Откройте командную строку
3. В командной строке перейдите в папку проекта
4. Для сборки выполните: mvnw.cmd clean package или mvn clean package
5. Для запуска выполните: java -jar target/ComfortableSoft-0.0.1-SNAPSHOT.jar
6. После запуска в браузере откройте: http://localhost:8080/swagger-ui/index.html#/
7. Нажмите Try it out и в качестве параметров для GET-запроса передайте парамеры: 
   - путь к локальному файлу в поле filePath в формате C:/путь/к/файлу/numbers.xlsx 
   - число N в поле n
8. Для остановки приложения в командной строке используйте Ctrl+C

API endpoint:
- GET /api/number/get_nmin_number?filePath=путь/к/файлу.xlsx&n=число

Проект использует:
- Spring Boot 3.5.6
- Java 19
- Maven 4.0.0
- Apache POI для работы с Excel
- Swagger для документации API