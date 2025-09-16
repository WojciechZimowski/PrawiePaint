package org.example.drawingapp;

import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

public  class Rectangle extends FilledShape {

    protected Rectangle(Color strokeColor, Color fillColor, Point2D p1, Point2D p2) {
        super(strokeColor, fillColor, p1, p2);
    }

    @Override
    public void draw(GraphicsContext gc) {
        double x = topLeft.getX();
        double y = topLeft.getY();
        double w = Math.max(0,rightBottom.getX() - x);
        double h = Math.max(0,rightBottom.getY() - y);

        gc.save();
        gc.setLineWidth(2.0);
        if(fillColor != null && !fillColor.equals(Color.TRANSPARENT)) {
            gc.setFill(fillColor);
            gc.fillRect(x, y, w, h);

        }
        gc.setStroke(fillColor);
        gc.fillRect(x,y,w,h);
        gc.restore();

    }
}
