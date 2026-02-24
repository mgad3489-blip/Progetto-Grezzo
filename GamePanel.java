import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class GamePanel extends JPanel implements Runnable {

    private Thread gameThread;
    private Enemy enemy;
    private Tower tower;

    private int baseHealth = 5;
    private boolean gameOver = false;

    public GamePanel() {
        this.setBackground(Color.DARK_GRAY);
        enemy = new Enemy();
        tower = new Tower(300, 170);

        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {
        while (true) {
            update();
            repaint();

            try {
                Thread.sleep(16); // ~60 FPS
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    private void update() {
        if (gameOver) return;

        enemy.update();

       tower.update();
        tower.tryAttack(enemy);

        if (enemy.getX() > getWidth()) {
            baseHealth--;
            enemy = new Enemy();
        }

        if (enemy.isDead()) {
            enemy = new Enemy();
        }

        if (baseHealth <= 0) {
            gameOver = true;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (!gameOver) {
            enemy.draw(g);
            tower.draw(g);

            g.setColor(Color.WHITE);
            g.drawString("Base HP: " + baseHealth, 10, 20);
        } else {
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("GAME OVER", 250, 200);
        }
    }
}