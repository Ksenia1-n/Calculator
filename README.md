# Калькулятор прямоугольника

Консольное приложение для вычисления параметров прямоугольника.

## Описание

Программа позволяет вычислить:
- Периметр
- Площадь
- Диагональ
- Длину описанной окружности
- Радиус вписанной окружности (только для квадрата)

## Запуск

### Способ 1: Через IDE
1. Откройте проект в IntelliJ IDEA/Eclipse
2. Запустите класс `App.java`

### Способ 2: Через терминал
```bash
# Компиляция
javac -d out src/main/java/ru/oivt/rectanglecli/App.java \
             src/main/java/ru/oivt/rectanglecli/ui/ConsoleUI.java \
             src/main/java/ru/oivt/rectanglecli/model/Rectangle.java \
             src/main/java/ru/oivt/rectanglecli/util/InputUtils.java

# Запуск
java -cp out ru.oivt.rectanglecli.Appjava -jar rectangle-calculator.jar