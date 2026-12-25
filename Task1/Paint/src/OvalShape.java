import java.awt.*;

public class OvalShape extends Shape{
    public OvalShape(int x, int y, int width, int height, Color color, boolean fill){
        super(x, y, width, height, color, fill);
    }

    @Override
    public void draw(Graphics2D graphics2D) {
        graphics2D.setColor(color);
        if (fill) {
            graphics2D.fillOval(x, y, width, height);
        } else graphics2D.drawOval(x, y, width, height);
    }
}
