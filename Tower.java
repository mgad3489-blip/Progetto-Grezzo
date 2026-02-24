import java.awt.*;

public class Tower {

    private int x;
    private int y;
    private int range = 150;
    private int damage = 2;
    private int fireRate = 30; // più basso = spara più veloce
    private int cooldown = 0;

    public Tower(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void update() {
        if (cooldown > 0) {
            cooldown--;
        }
    }

    public void tryAttack(Enemy enemy) {
        if (enemy == null) return;

        int dx = enemy.getX() - x;
        int dy = enemy.getY() - y;
        double distance = Math.sqrt(dx * dx + dy * dy);

        if (distance < range && cooldown <= 0) {
            enemy.takeDamage(damage);
            cooldown = fireRate;
        }
    }

    public void draw(Graphics g) {
        g.setColor(Color.BLUE);
        g.fillRect(x, y, 40, 40);
    }
}