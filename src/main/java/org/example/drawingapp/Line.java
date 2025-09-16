package org.example.drawingapp;

import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public class Line extends Shape{

    public Line(Color strokeColor, Point2D p1, Point2D p2) {
        super(strokeColor, p1, p2);
    }

    @Override
    public void draw(GraphicsContext gc) {
        gc.save();
        gc.setLineWidth(2.0);
        gc.setStroke(strokeColor);
        gc.strokeLine(topLeft.getX(),topLeft.getY(),rightBottom.getX(),rightBottom.getY());
        gc.restore();
    }

}
