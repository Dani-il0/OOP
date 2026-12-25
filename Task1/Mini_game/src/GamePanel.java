import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.util.Random;

public class GamePanel extends JPanel implements KeyListener {

    int playerLane = 2;
    long lastTime;
    boolean gameOver = false;
    double speed = 500;
    Timer timer;
    ArrayList<Car> cars = new ArrayList<>();
    Road road = new Road();
    Random random = new Random();

    @Override
    protected void paintComponent(Graphics graphics){
        super.paintComponent(graphics);

        Graphics2D graphics2D = (Graphics2D) graphics;

        road.draw(graphics2D);

        double playerX = 25;
        double playerY = 155 + playerLane * 100;

        graphics2D.setColor(Color.BLUE);
        graphics2D.fill(new Rectangle2D.Double(playerX, playerY + 15, 50, 30));

        graphics2D.setColor(Color.LIGHT_GRAY);
        graphics2D.fill(new Rectangle2D.Double(playerX + 10, playerY + 5, 30, 20));

        graphics2D.setColor(Color.BLACK);
        graphics2D.fill(new Ellipse2D.Double(playerX + 5, playerY + 38, 12, 12));
        graphics2D.fill(new Ellipse2D.Double(playerX + 33, playerY + 38, 12, 12));

        for (Car car : cars){
            car.draw(graphics2D);
        }

        if (gameOver){
            graphics.setColor(Color.RED);
            graphics.setFont(new Font("Arial", Font.BOLD | Font.ITALIC, 50));
            graphics.drawString("GAME OVER", 250, 400);
        }
    }

    private void checkCollision() {

        int playerX = 25;
        int playerY = 155 + playerLane * 100;

        Rectangle playerRect = new Rectangle(playerX, playerY, 50, 50);

        for (Car car : cars) {

            int carY = 155 + car.carLane * 100;

            Rectangle enemyRect = new Rectangle((int) car.carX, carY, 50, 50);

            if (playerRect.intersects(enemyRect)) {
                gameOver = true;
                timer.stop();
                repaint();
            }
        }
    }

    public GamePanel(){
        setFocusable(true);
        addKeyListener(this);

        lastTime = System.nanoTime();

        cars.add(new Car(speed, 800, 0));
        cars.add(new Car(speed, 1000, 2));
        cars.add(new Car(speed, 1200, 4));
        cars.add(new Car(speed, 1100, 3));
        cars.add(new Car(speed, 1300, 2));
        cars.add(new Car(speed, 1300, 1));
        cars.add(new Car(speed, 1400, 0));
        cars.add(new Car(speed, 1500, 3));
        cars.add(new Car(speed, 1400, 1));

        timer = new Timer(1, e -> {
            long now = System.nanoTime();
            double deltaTime = (now - lastTime) / 1_000_000_000.0;
            lastTime = now;
            road.update(deltaTime);
            for (Car car : cars){
                car.carX -= car.carSpeed * deltaTime;

                if (car.carX < -50){
                    car.carX = 800;
                    car.carLane = random.nextInt(5);
                }
            }
            checkCollision();
            repaint();
        });
        timer.start();
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_UP && playerLane > 0){
            playerLane --;
            //repaint();
        }
        if (e.getKeyCode() == KeyEvent.VK_DOWN && playerLane < 4){
            playerLane ++;
            //repaint();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {

    }

}
