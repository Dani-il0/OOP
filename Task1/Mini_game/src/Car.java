import java.awt.*;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;

public class Car {
    double carSpeed;
    double carX;
    int carLane;

    public Car(double carSpeed, double carX, int carLane){
        this.carSpeed = carSpeed;
        this.carX = carX;
        this.carLane = carLane;
    }

    public void draw(Graphics2D graphics2D){
        int carY = 155 + carLane * 100;

        graphics2D.setColor(Color.RED);
        graphics2D.fill(new Rectangle2D.Double(carX, carY + 15, 50, 30));

        graphics2D.setColor(Color.LIGHT_GRAY);
        graphics2D.fill(new Rectangle2D.Double(carX + 10, carY + 5, 30, 20));

        graphics2D.setColor(Color.BLACK);
        graphics2D.fill(new Ellipse2D.Double(carX + 5, carY + 38, 12, 12));
        graphics2D.fill(new Ellipse2D.Double(carX + 33, carY + 38, 12, 12));
    }
}
