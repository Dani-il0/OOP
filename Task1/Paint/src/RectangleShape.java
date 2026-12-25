import java.awt.*;

public class RectangleShape extends Shape{
    public RectangleShape(int x, int y, int width, int height, Color color, boolean fill) {
        super(x, y, width, height, color, fill);

    }

    @Override
    public void draw(Graphics2D graphics2D){
        graphics2D.setColor(color);
        if (fill){
            graphics2D.fillRect(x, y, width, height);
        } else {
            graphics2D.drawRect(x, y, width, height);
        }
    }

}
