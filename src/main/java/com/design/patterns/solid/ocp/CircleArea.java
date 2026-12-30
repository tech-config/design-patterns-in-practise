package com.design.patterns.solid.ocp;

public class CircleArea implements Shape {

    private final int radius;

    public CircleArea(int radius) {
        this.radius = radius;
    }

    @Override
    public int calculateArea() {
        return radius * radius;
    }
}
