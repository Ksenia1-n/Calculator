
package ru.oivt.rectanglecli.ui;

import ru.oivt.rectanglecli.model.Rectangle;
import ru.oivt.rectanglecli.util.InputUtils;

import java.util.Scanner;

public class ConsoleUI {
    private Scanner scanner;
    private Rectangle currentRectangle;
    private boolean isRunning;
    
    public void run() {
        scanner = new Scanner(System.in);
        isRunning = true;  
        
        printHeader();
        inputRectangle();
        
       
        while (isRunning) {
            printMenu();
            int choice = InputUtils.readInt(scanner, "Ваш выбор (1-7): ", 1, 7);
            handleChoice(choice);
        }
        
        System.out.println("\nДо свидания!");
        scanner.close();
    }
  
    
    private void printHeader() {
        System.out.println("\n=== КАЛЬКУЛЯТОР ПРЯМОУГОЛЬНИКА ===\n");
    }
    
    private void inputRectangle() {
        System.out.println("--- Ввод данных ---");
        
        
  
        double a = 5.0;  // временное значение
        double b = 3.0;  // временное значение
        
        System.out.printf("Сторона a: %.2f (временное значение)\n", a);
        System.out.printf("Сторона b: %.2f (временное значение)\n", b);
        
        currentRectangle = new Rectangle(a, b);
        System.out.printf("Создан прямоугольник: a = %.2f, b = %.2f\n\n", a, b);
    }
    private void printMenu() {
        System.out.println("--- МЕНЮ ---");
        System.out.println("1. Периметр");
        System.out.println("2. Площадь");
        System.out.println("7. Выход");
        System.out.println("------------");
    }
}