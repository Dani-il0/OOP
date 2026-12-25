import javax.swing.*;
import java.awt.*;

public class PaintFrame extends JFrame {

    private static final int WIDTH = 1050;
    private static final int HEIGHT = 900;

    public PaintFrame(){

        setTitle("Paint");
        setSize(WIDTH, HEIGHT);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        CanvasPanel canvasPanel = new CanvasPanel();
        add(canvasPanel, BorderLayout.CENTER);
        add(new ToolPanel(canvasPanel), BorderLayout.NORTH);
        add(new ColorPanel(canvasPanel), BorderLayout.WEST);
        setVisible(true);
    }
}
