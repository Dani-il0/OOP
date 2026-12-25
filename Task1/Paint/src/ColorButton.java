import javax.swing.*;
import java.awt.*;

public class ColorButton extends JButton {
    private Color color;
    private boolean selected = false;

    public ColorButton(Color color, CanvasPanel canvasPanel){
        this.color = color;

        setContentAreaFilled(false);
        setBorderPainted(false);
        setFocusPainted(false);

        setPreferredSize(new Dimension(40, 40));
        setMaximumSize(new Dimension(40, 40));
        setMinimumSize(new Dimension(40, 40));
        setAlignmentX(Component.CENTER_ALIGNMENT);

        addActionListener(e -> canvasPanel.setCurrentColor(color));
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        Graphics2D graphics2D = (Graphics2D) graphics;
        super.paintComponent(graphics2D);
        graphics2D.setColor(color);
        graphics2D.fillOval(0, 0, getWidth(), getHeight());
        if (selected) {
            graphics2D.setColor(Color.DARK_GRAY);
            graphics2D.setStroke(new BasicStroke(4));
            graphics2D.drawOval(1, 1, getWidth() - 1, getHeight() - 1);
        }
    }

    public void setSelected(boolean selected) {
        this.selected = selected;
        repaint();
    }

}
