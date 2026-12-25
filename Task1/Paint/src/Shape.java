import java.awt.*;

public abstract class Shape {
    protected int x;
    protected int y;
    protected int width;
    protected int height;
    protected Color color;
    protected boolean fill;

    public Shape(int x, int y, int width, int height, Color color, boolean fill){
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.color = color;
        this.fill = fill;
    }

    public abstract void draw(Graphics2D graphics2D);
}
