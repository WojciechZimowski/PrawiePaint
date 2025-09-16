package org.example.drawingapp;

import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

import static org.example.drawingapp.HelloController.maxPoint;
import static org.example.drawingapp.HelloController.minPoint;

public abstract class Shape {
    protected Color strokeColor;
    protected Point2D topLeft;
    protected Point2D rightBottom;

    public Shape(Color strokeColor, Point2D p1, Point2D p2) {
        this.strokeColor = strokeColor;
        this.topLeft = minPoint(p1,p2);
        this.rightBottom = maxPoint(p1,p2);
    }
    public abstract void draw(GraphicsContext gc);
}
