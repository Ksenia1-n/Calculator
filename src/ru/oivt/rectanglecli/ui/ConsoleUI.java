
package ru.oivt.rectanglecli.ui;

import ru.oivt.rectanglecli.model.Rectangle;
import ru.oivt.rectanglecli.util.InputUtils;

import java.util.Scanner;

public class ConsoleUI {
    private Scanner scanner;
    private Rectangle currentRectangle;
    private boolean isRunning;
    private static final double EPS = 1e-9;
    
    // ========== ГЛАВНЫЙ МЕТОД ==========
    
    public void run() {
        scanner = new Scanner(System.in);
        isRunning = true;
        
        printHeader();
        inputRectangle();
        
        while (isRunning) {
            printMenu();
            int choice = InputUtils.readInt(scanner, "\nВаш выбор (1-7): ", 1, 7);
            handleChoice(choice);
        }
        
        System.out.println("\nСпасибо за использование! До свидания!");
        scanner.close();
    }
    
    // ========== ВВОД И ВЫВОД ==========
    
    private void printHeader() {
        System.out.println("\n=================================");
        System.out.println("     КАЛЬКУЛЯТОР ПРЯМОУГОЛЬНИКА");
        System.out.println("=================================\n");
    }
    
    private void inputRectangle() {
        System.out.println("--- ВВОД ДАННЫХ ---");
        double a = InputUtils.readPositiveDouble(scanner, "Сторона a: ");
        double b = InputUtils.readPositiveDouble(scanner, "Сторона b: ");
        
        currentRectangle = new Rectangle(a, b);
        System.out.println("\n--- СОЗДАН ПРЯМОУГОЛЬНИК ---");
        System.out.printf("a = %.2f, b = %.2f\n\n", a, b);
    }
    
    private void printMenu() {
        System.out.println("--- МЕНЮ ---");
        System.out.println("1. Периметр");
        System.out.println("2. Площадь");
        System.out.println("3. Диагональ");
        System.out.println("4. Длина описанной окружности");
        System.out.println("5. Радиус вписанной окружности");
        System.out.println("6. Новые параметры");
        System.out.println("7. Выход");
        System.out.println("------------");
    }
    
    // ========== ОБРАБОТКА ВЫБОРА ==========
    
    private void handleChoice(int choice) {
        switch (choice) {
            case 1: showPerimeter(); break;
            case 2: showArea(); break;
            case 3: showDiagonal(); break;
            case 4: showCircumscribedCircle(); break;
            case 5: showInscribedCircle(); break;
            case 6: inputRectangle(); return;
            case 7: isRunning = false; return;
        }
        InputUtils.pause(scanner);
    }
    
    // ========== ВЫЧИСЛЕНИЯ ==========
    
    private void showPerimeter() {
        double result = currentRectangle.perimeter();
        double a = currentRectangle.getA();
        double b = currentRectangle.getB();
        
        printResult("Периметр", result);
        System.out.printf("Формула: 2 × (%.2f + %.2f) = %.2f\n", a, b, result);
    }
    
    private void showArea() {
        double result = currentRectangle.area();
        double a = currentRectangle.getA();
        double b = currentRectangle.getB();
        
        printResult("Площадь", result);
        System.out.printf("Формула: %.2f × %.2f = %.2f\n", a, b, result);
    }
    
    private void showDiagonal() {
        double result = currentRectangle.diagonal();
        double a = currentRectangle.getA();
        double b = currentRectangle.getB();
        
        printResult("Диагональ", result);
        System.out.printf("Формула: √(%.2f² + %.2f²) = %.2f\n", a, b, result);
    }
    
    private void showCircumscribedCircle() {
        double diagonal = currentRectangle.diagonal();
        double result = Math.PI * diagonal;
        
        printResult("Длина описанной окружности", result);
        System.out.printf("Формула: π × %.2f = %.2f\n", diagonal, result);
    }
    
    private void showInscribedCircle() {
        if (isSquare()) {
            double radius = currentRectangle.inscribedCircleRadius();
            double side = currentRectangle.getA();
            
            printResult("Радиус вписанной окружности", radius);
            System.out.printf("Формула: %.2f / 2 = %.2f\n", side, radius);
        } else {
            System.out.println("\n--- РЕЗУЛЬТАТ ---");
            System.out.println("⚠️ Вписанная окружность существует только для квадрата!");
            System.out.printf("a = %.2f, b = %.2f (разница = %.6f)\n", 
                currentRectangle.getA(), currentRectangle.getB(),
                Math.abs(currentRectangle.getA() - currentRectangle.getB()));
        }
    }
    
    // ========== ВСПОМОГАТЕЛЬНЫЕ МЕТОДЫ ==========
    
    private boolean isSquare() {
        return Math.abs(currentRectangle.getA() - currentRectangle.getB()) < EPS;
    }
    
    private void printResult(String name, double value) {
        System.out.println("\n--- РЕЗУЛЬТАТ ---");
        System.out.printf("%s = %.2f\n", name, value);
    }
}