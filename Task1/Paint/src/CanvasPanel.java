import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;


public class CanvasPanel extends JPanel {

    private final ArrayList<Shape> shapes = new ArrayList<>();
    private Tool currentTool = Tool.RECTANGULAR;
    private boolean fill = false;
    private Color color = Color.black;

    public CanvasPanel() {

        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int x = e.getX();
                int y = e.getY();
                Shape shape = createShape(x, y);
                if (shape != null){
                    shapes.add(shape);
                    repaint();
                }
            }
        });
    }


    @Override
    protected void paintComponent(Graphics graphics){
        super.paintComponent(graphics);

        Graphics2D graphics2D = (Graphics2D) graphics;

        for (Shape shape : shapes){
            shape.draw(graphics2D);
        }
    }

    private Shape createShape(int x, int y){
        switch (currentTool){
            case OVAL -> {
                return new OvalShape(x, y,200, 300, color, fill);
            }
            case RECTANGULAR -> {
                return new RectangleShape(x, y,200, 300, color, fill);
            }
            default -> {
                return null;
            }
        }
    }

    public void toggleFilled() {
        this.fill = !this.fill;
    }

    public void setCurrentTool(Tool tool){
        this.currentTool = tool;
    }

    public void setCurrentColor(Color color){
        this.color = color;
    }

    public void clearCanvas(){
        shapes.clear();
        repaint();
    }

}
