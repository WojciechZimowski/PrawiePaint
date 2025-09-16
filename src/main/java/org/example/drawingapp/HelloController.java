package org.example.drawingapp;

import javafx.fxml.FXML;
import javafx.geometry.Point2D;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.control.ColorPicker;
import javafx.scene.control.RadioButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.List;

public class HelloController {
   @FXML private Canvas canvas;
    @FXML private RadioButton lineButton;
    @FXML private RadioButton ellipseButton;
    @FXML private RadioButton rectangleButton;
    @FXML private ColorPicker strokeColorPicker;
    @FXML private ColorPicker fillColorPicker;
    @FXML private Button newButton;
    @FXML private Button openButton;
    @FXML private Button saveButton;

    private enum Mode { LINE,RECTANGLE, ELLIPSE}
    private Mode currentMode = Mode.LINE;

    private Point2D startPoint;
    private Point2D currentPoint;
    private final List<Shape> shapes = new ArrayList<>();

    @FXML
    public void initialize() {
        strokeColorPicker.setValue(Color.BLACK);
        fillColorPicker.setValue(Color.LIGHTGRAY);


        lineButton.setOnAction(e->currentMode = Mode.LINE);
        ellipseButton.setOnAction(e->currentMode = Mode.RECTANGLE);
        rectangleButton.setOnAction(e->currentMode = Mode.RECTANGLE);

        canvas.addEventHandler(MouseEvent.MOUSE_PRESSED, this ::onMousePressed);
        canvas.addEventHandler(MouseEvent.MOUSE_DRAGGED, this :: onMouseDragged);
        canvas.addEventHandler(MouseEvent.MOUSE_RELEASED, this :: onMouseRelesed);
    }

    private void onMouseRelesed(MouseEvent mouseEvent) {
        if(startPoint==null)return;
        Point2D endPoint = new Point2D(mouseEvent.getX(),mouseEvent.getY());
        Shape s = null;
        Color stroke = strokeColorPicker.getValue();
        Color fill = fillColorPicker.getValue();
        switch (currentMode) {
            case LINE-> s = new Line(stroke,startPoint,endPoint);
            case RECTANGLE -> s = new Rectangle(stroke,fill,startPoint,endPoint);
            case ELLIPSE ->  s = new Ellipse(stroke,fill,startPoint,endPoint);
        }
        if(s!=null) shapes.add(s);

        startPoint = null;
        currentPoint = null;
        redraw();
    }
    private void onMousePressed(MouseEvent mouseEvent) {
        startPoint = new Point2D(mouseEvent.getX(), mouseEvent.getY());
        currentPoint =startPoint;

    }
    private void onMouseDragged(MouseEvent mouseEvent) {
       currentPoint = new Point2D(mouseEvent.getX(), mouseEvent.getY());
       redraw();
    }
    private void redraw() {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setFill(Color.WHITE);
        gc.fillRect(0,0,canvas.getWidth(),canvas.getHeight());

        for(Shape s: shapes) {
            s.draw(gc);
        }
        if(startPoint!=null && currentPoint!=null) {
            gc.setLineDashes(6);
            gc.setStroke(strokeColorPicker.getValue().deriveColor(0,1,1,0.8));
            gc.setLineWidth(2.0);
            switch (currentMode) {
                case LINE -> gc.strokeLine(startPoint.getX(), startPoint.getY(),
                        currentPoint.getX(), currentPoint.getY());
                case RECTANGLE -> {
                    Point2D tl = minPoint(startPoint, currentPoint);
                    Point2D rb = maxPoint(startPoint, currentPoint);
                    gc.strokeRect(tl.getX(), tl.getY(),
                            rb.getX()-tl.getX(), rb.getY()-tl.getY());
                }
                case ELLIPSE -> {
                    Point2D tl = minPoint(startPoint, currentPoint);
                    Point2D rb = maxPoint(startPoint, currentPoint);
                    gc.strokeOval(tl.getX(), tl.getY(),
                            rb.getX()-tl.getX(), rb.getY()-tl.getY());
                }
            }
            gc.setLineDashes(0);
        }
        }
        public static Point2D minPoint(Point2D p1, Point2D p2) {
        return new Point2D(Math.min(p1.getX(),p2.getX()),Math.min(p1.getY(),p2.getY()));
        }
        public static Point2D maxPoint(Point2D p1, Point2D p2) {
        return new Point2D(Math.max(p1.getX(),p2.getX()),Math.max(p1.getY(),p2.getY()));
        }
    }


