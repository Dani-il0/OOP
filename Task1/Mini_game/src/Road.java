import java.awt.*;

public class Road {

    double road = 0;

    public void draw(Graphics2D graphics2D){
        graphics2D.setColor(new Color(50, 130, 50));
        graphics2D.fillRect(0, 0, 800, 800);

        graphics2D.setColor(new Color(60, 60, 60));
        graphics2D.fillRect(0, 130, 800, 500);

        graphics2D.setColor(new Color(160, 160, 160));

        graphics2D.drawLine(0, 130, 800, 130);
        graphics2D.drawLine(0, 630, 800, 630);

        for (int countLine = 1; countLine < 5; countLine++) {

            int yLine = 130 + countLine * 100;

            for (int x = -60; x < 800; x += 60) {
                double drawX = x + road;
                graphics2D.fillRect((int) drawX, yLine - 2, 35, 4);
            }
        }
    }

    public void update(double deltaTime){
        road -= 300 * deltaTime;
        if (road <= -60){
            road += 60;
        }
    }
}
