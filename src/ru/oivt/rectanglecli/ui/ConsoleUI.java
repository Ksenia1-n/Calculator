
package ru.oivt.rectanglecli.ui;

import ru.oivt.rectanglecli.model.Rectangle;
import ru.oivt.rectanglecli.util.InputUtils;

import java.util.Scanner;

public class ConsoleUI {
    private Scanner scanner;
    private Rectangle currentRectangle;
    private boolean isRunning;
    private static final double EPS = 1e-9;  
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
        double a = InputUtils.readPositiveDouble(scanner, "Сторона a: ");
        double b = InputUtils.readPositiveDouble(scanner, "Сторона b: ");
        
        currentRectangle = new Rectangle(a, b);
        System.out.printf("Создан прямоугольник: a = %.2f, b = %.2f\n\n", a, b);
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
    
    private void handleChoice(int choice) {
        switch (choice) {
            case 1:
                showPerimeter();
                break;
            case 2:
                showArea();
                break;
            case 3:
                showDiagonal();
                break;
            case 4:
                showCircumscribedCircle();
                break;
            case 5:
                showInscribedCircle();
                break;
            case 6:
                inputRectangle();  
                return; 
            case 7:
                isRunning = false;
                return;
            default:
                System.out.println("Неверный выбор. Попробуйте снова.");
                return;
        }
        

        InputUtils.pause(scanner);
    }
    
    // Периметр
    private void showPerimeter() {
        double result = currentRectangle.perimeter();
        System.out.printf("\nПериметр = %.2f\n", result);
        System.out.printf("(Формула: 2·(%.2f + %.2f))\n", 
            currentRectangle.getA(), currentRectangle.getB());
    }
    
    // Площадь
    private void showArea() {
        double result = currentRectangle.area();
        System.out.printf("\nПлощадь = %.2f\n", result);
        System.out.printf("(Формула: %.2f · %.2f)\n", 
            currentRectangle.getA(), currentRectangle.getB());
    }
    
    // Диагональ
    private void showDiagonal() {
        double result = currentRectangle.diagonal();
        System.out.printf("\nДиагональ = %.2f\n", result);
        System.out.printf("(Формула: √(%.2f² + %.2f²))\n", 
            currentRectangle.getA(), currentRectangle.getB());
    }
    
    // Длина описанной окружности
    private void showCircumscribedCircle() {
        double diagonal = currentRectangle.diagonal();
        double result = Math.PI * diagonal;
        System.out.printf("\nДлина описанной окружности = %.2f\n", result);
        System.out.printf("(Формула: π · d, где d = %.2f)\n", diagonal);
    }
    
    // Радиус вписанной окружности
    private void showInscribedCircle() {
        if (isSquare()) {
            double radius = currentRectangle.inscribedCircleRadius();
            System.out.printf("\nРадиус вписанной окружности = %.2f\n", radius);
            System.out.printf("(Формула: min(%.2f, %.2f) / 2)\n", 
                currentRectangle.getA(), currentRectangle.getB());
        } else {
            System.out.println("\n⚠️ Вписанная окружность существует только для квадрата!");
            System.out.printf("(a = %.2f, b = %.2f, разница = %.6f)\n", 
                currentRectangle.getA(), currentRectangle.getB(),
                Math.abs(currentRectangle.getA() - currentRectangle.getB()));
        }
    }
    
    // Проверка, является ли прямоугольник квадратом
    private boolean isSquare() {
        return Math.abs(currentRectangle.getA() - currentRectangle.getB()) < EPS;
    }
}