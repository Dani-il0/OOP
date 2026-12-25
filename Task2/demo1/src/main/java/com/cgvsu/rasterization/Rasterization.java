package com.cgvsu.rasterization;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.PixelWriter;
import javafx.scene.paint.Color;

public class Rasterization {

    public static void drawLineDDA(GraphicsContext graphicsContext,
                                   int x1, int y1, int x2, int y2,
                                   Color color1, Color color2) {
        PixelWriter pixelWriter = graphicsContext.getPixelWriter();
        int dx = x2 - x1;
        int dy = y2 - y1;
        int steps = Math.max(Math.abs(dx), Math.abs(dy));
        if (steps == 0) {
            pixelWriter.setColor(x1, y1, color1);
            return;
        }
        double xStep = (double) dx / steps;
        double yStep = (double) dy / steps;
        double x = x1;
        double y = y1;
        for (int i = 0; i <= steps; i++) {
            double t = (double) i / steps;
            double red = color1.getRed() + (color2.getRed() - color1.getRed()) * t;
            double green = color1.getGreen() + (color2.getGreen() - color1.getGreen()) * t;
            double blue = color1.getBlue() + (color2.getBlue() - color1.getBlue()) * t;
            double alpha = color1.getOpacity() + (color2.getOpacity() - color1.getOpacity()) * t;
            pixelWriter.setColor((int) Math.round(x), (int) Math.round(y),
                    new Color(red, green, blue, alpha));
            x += xStep;
            y += yStep;
        }
    }
}
