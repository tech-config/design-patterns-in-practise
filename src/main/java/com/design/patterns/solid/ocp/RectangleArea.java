package com.design.patterns.solid.ocp;

public class RectangleArea implements Shape {

    private final int len;
    private final int wid;

    public RectangleArea(int len, int wid) {
        this.len = len;
        this.wid = wid;
    }

    @Override
    public int calculateArea() {
        return len * wid;
    }
}
