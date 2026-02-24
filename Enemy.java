import java.awt.*;

public class Enemy {

    private int x = 0;
    private int y = 180;
    private int speed = 1;
    private int health = 100;
    private int maxHealth = 100;

    public void update() {
        x += speed;
    }

    public void draw(Graphics g) {
        g.setColor(Color.RED);
        g.fillRect(x, y, 30, 30);

        g.setColor(Color.GREEN);
        int hpWidth = (int)(30 * ((double)health / maxHealth));
        g.fillRect(x, y - 10, hpWidth, 5);
    }

    public void takeDamage(int damage) {
        health -= damage;
    }

    public boolean isDead() {
        return health <= 0;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}