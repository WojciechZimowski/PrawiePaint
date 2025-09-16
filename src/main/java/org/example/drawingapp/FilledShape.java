package org.example.drawingapp;

import javafx.geometry.Point2D;
import javafx.scene.paint.Color;

public abstract class FilledShape extends Shape {
    protected Color fillColor;

    protected FilledShape(Color strokeColor, Color fillColor, Point2D p1, Point2D p2) {
        super(strokeColor, p1, p2);
        this.fillColor = fillColor;
    }
}
