package com.cgvsu.rasterizationfxapp;

import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import com.cgvsu.rasterization.Rasterization;

public class RasterizationController {
    @FXML
    private Canvas canvas;

    @FXML
    private void initialize() {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        Rasterization.drawLineDDA(gc, 50, 50, 350, 200, Color.RED, Color.BLUE);
        Rasterization.drawLineDDA(gc, 50, 250, 350, 250, Color.GREEN, Color.RED);
        Rasterization.drawLineDDA(gc, 400, 50, 400, 250, Color.BLUE, Color.ORANGE);
        Rasterization.drawLineDDA(gc, 350, 350, 50, 280, Color.RED, Color.GREEN);
        Rasterization.drawLineDDA(gc, 50, 450, 350, 380, Color.PURPLE, Color.ORANGE);
        Rasterization.drawLineDDA(gc, 500, 450, 450, 280, Color.BLUE, Color.RED);
        Rasterization.drawLineDDA(gc, 600, 350, 600, 350, Color.RED, Color.BLUE);
    }
}
