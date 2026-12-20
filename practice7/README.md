# Практическая работа № 7. Алгоритмы на матрицах

Основа — [шаблон преподавателя](https://gitverse.ru/pavlov24/algo-matrix-example).

Для запуска нужны JDK 17+ и Maven. Из корня репозитория:

```bash
cd practice7
mvn package
java -jar target/image-matrix-lab-student-1.0.0.jar
```

В IntelliJ IDEA можно открыть `practice7/pom.xml` и запустить [ImageLabApp](src/main/java/pavlov24/imagelab/ImageLabApp.java).
В приложении есть картинка для примера и кнопка для загрузки своего изображения.

В [преобразованиях](src/main/java/pavlov24/imagelab/transform) реализованы регулировка RGB, размытие по формуле
C = Hy · A · Hxᵀ с обычным или блочным умножением, поворот вокруг центра и сепия.
На вкладке [анимации](src/main/java/pavlov24/imagelab/animation) доступны появление, исчезновение и пульсация.
Для каждого эффекта есть отдельный пример в методе `main` его класса.
