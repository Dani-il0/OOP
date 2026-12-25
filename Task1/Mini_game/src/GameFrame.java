import javax.swing.*;

public class GameFrame extends JFrame {

    private static final int WIDTH = 800;
    private static final int HEIGHT = 800;

    public GameFrame(){

        setTitle("Game");
        setSize(WIDTH, HEIGHT);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        add(new GamePanel());

        setVisible(true);
    }
}
