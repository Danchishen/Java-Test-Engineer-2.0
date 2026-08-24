package org.example;

public interface Shape {
    double getArea();
    String getFillColor();
    String getBorderColor();

    double[] getSides();

    default double getPerimeter() {
        double sum = 0;
        for (double side : getSides()) {
            sum += side;
        }
        return sum;
    }
}