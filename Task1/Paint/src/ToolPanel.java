import javax.swing.*;
import java.awt.*;

public class ToolPanel extends JPanel {

    public ToolPanel(CanvasPanel canvasPanel){

        setBackground(new Color(200, 200, 200));
        setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        JButton rec = new JButton("Прямоугольник");
        JButton oval = new JButton("Овал");
        JButton fill = new JButton("Заливка");
        JButton clear = new JButton("Очистить");

        add(rec);
        add(oval);
        add(fill);
        add(clear);

        rec.addActionListener(e -> canvasPanel.setCurrentTool(Tool.RECTANGULAR));
        oval.addActionListener(e -> canvasPanel.setCurrentTool(Tool.OVAL));
        fill.addActionListener(e -> canvasPanel.toggleFilled());
        clear.addActionListener(e -> canvasPanel.clearCanvas());
    }
}
