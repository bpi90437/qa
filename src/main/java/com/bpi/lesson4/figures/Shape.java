
package com.bpi.lesson4.figures;

public interface Shape {

    double calculateArea();

    double[] getSideLengths();

    String getFillColor();

    String getBorderColor();

    default double calculatePerimeter() {
        double perimeter = 0;

        for (double side : getSideLengths()) {
            perimeter += side;
        }

        return perimeter;
    }

    default void printInfo() {
        System.out.println("Периметр: " + calculatePerimeter());
        System.out.println("Площадь: " + calculateArea());
        System.out.println("Цвет заливки: " + getFillColor());
        System.out.println("Цвет границы: " + getBorderColor());
        System.out.println();
    }
}
