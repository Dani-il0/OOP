import javax.swing.*;
import java.awt.*;

public class ColorPanel extends JPanel {

    private ColorButton selectedButton;

    public ColorPanel(CanvasPanel canvasPanel){

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(new Color(200, 200, 200));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        Color[] colors = {
                Color.RED,
                Color.ORANGE,
                Color.YELLOW,
                Color.GREEN,
                Color.CYAN,
                Color.BLUE,
                new Color(148, 0, 211),
                Color.BLACK,
                Color.WHITE
        };

        for (Color color : colors){
            ColorButton button = new ColorButton(color, canvasPanel);
            add(button);
            add(Box.createVerticalStrut(8));
            button.addActionListener(e -> selectButton(button));
        }
    }

    private void selectButton(ColorButton button) {
        if (selectedButton != null) {
            selectedButton.setSelected(false);
        }

        selectedButton = button;
        selectedButton.setSelected(true);
    }
}
