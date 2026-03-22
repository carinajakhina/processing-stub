1. Сборка проекта
mvn clean package

2.1. Запуск без профиля (Порт: 8080, задержка: 1 секунда)

java -Xms2g -Xmx4g -jar target/processing-stub-1.0.0.jar


2.2. Запуск с профилем test1 (Порт: 7770, задержка: 2 секунды)

java -Xms2g -Xmx4g -jar target/processing-stub-1.0.0.jar --spring.profiles.active=test1


2.3. Запуск с профилем test2 (Порт: 7775, задержка: 4 секунды)

java -Xms2g -Xmx4g -jar target/processing-stub-1.0.0.jar --spring.profiles.active=test2
