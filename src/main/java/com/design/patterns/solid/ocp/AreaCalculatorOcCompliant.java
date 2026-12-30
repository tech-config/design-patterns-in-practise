package com.design.patterns.solid.ocp;

/**
 * Each area calculator are new classes behind an interface.
 */
public class AreaCalculatorOcCompliant {

    public static void main(String[] args) {
        Shape circle = new CircleArea(5);
        System.out.println(circle.calculateArea());

        Shape rectangle = new RectangleArea(1,2);
        System.out.println(rectangle.calculateArea());
    }
}
