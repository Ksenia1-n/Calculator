package ru.oivt.rectanglecli;

import ru.oivt.rectanglecli.ui.ConsoleUI;

public class App {
    public static void main(String[] args) {
        // Создаем и запускаем пользовательский интерфейс
        ConsoleUI ui = new ConsoleUI();
        ui.run();
    }
}
