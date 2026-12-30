package com.design.patterns.solid.ocp;

import com.design.patterns.model.Circle;
import com.design.patterns.model.Rectangle;

/**
 * You should be able to add behaviour without changing the working code,
 * usually by new classes behind an interface.
 */
public class AreaCalculatorOcViolation {
    int calculateArea(Object shape) {
        int area = 0;
        if (shape instanceof Circle) {
            int radius = ((Circle) shape).getRadius();
            area = radius * radius;
        } else if (shape instanceof Rectangle) {
            int len = ((Rectangle) shape).getLength();
            int wid = ((Rectangle) shape).getWidth();
            area = len * wid;
        }
        return area;
    }
}
