package ru.oivt.rectanglecli.model;

public class Rectangle {
    private final double a;
    private final double b;

    public Rectangle(double a, double b) {
        if (a <= 0 || b <= 0) {
            throw new IllegalArgumentException("Стороны должны быть положительными числами");
        }
        this.a = a;
        this.b = b;
    }

    public double getA() {
        return a;
    }

    public double getB() {
        return b;
    }

    public double perimeter() {
        return 2 * (a + b);
    }

    public double area() {
        return a * b;
    }

    public double diagonal() {
        return Math.sqrt(a * a + b * b);
    }

    public double circumscribedCircleLength() {
        // Длина окружности, описанной вокруг прямоугольника
        // Диаметр = диагональ прямоугольника
        return Math.PI * diagonal();
    }
    public double inscribedCircleRadius() {
        // Радиус вписанной окружности существует только для квадрата
        if (Math.abs(a - b) > 1e-9) {
            throw new IllegalStateException("Вписанная окружность существует только для квадрата");
        }
        return a / 2.0;
    }

    public boolean isSquare() {
        return Math.abs(a - b) < 1e-9;
    }

    @Override
    public String toString() {
        return String.format("Прямоугольник: a = %.2f, b = %.2f", a, b);
    }
}