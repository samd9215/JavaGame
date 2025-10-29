package game;

import city.cs.engine.*;
import javax.swing.*;
import java.awt.*;

public class GameView extends UserView {
    private int level = 1;
    private int health = 100;
    private int score = 0;
    private int bossHealth = 200;

    private Image background1;
    private Image background2;
    private Image background3;
    private Image currentBackground;

    private BossEnemy boss;

    public GameView(World world, int width, int height) {
        super(world, width, height);


        background1 = new ImageIcon("data/background1.png").getImage();
        background2 = new ImageIcon("data/background2.png").getImage();
        background3 = new ImageIcon("data/background3.png").getImage();

        currentBackground = background2;
    }

    public void setLevelBackground(int level) {
        this.level = level;
        if (level == 1) {
            currentBackground = background2;
        } else if (level == 2) {
            currentBackground = background1;
        } else if (level == 3) {
            currentBackground = background3;
        }
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public void setBoss(BossEnemy boss) {
        this.boss = boss;
    }

    @Override
    protected void paintBackground(Graphics2D g) {
        super.paintBackground(g);

        g.setColor(Color.BLACK);
        g.fillRect(0, 0, getWidth(), getHeight());

        if (currentBackground != null) {
            g.drawImage(currentBackground, 0, 0, getWidth(), getHeight(), this);
        }
    }

    @Override
    protected void paintForeground(Graphics2D g) {
        super.paintForeground(g);

        if (level == 3 && boss != null) {
            g.setColor(Color.RED);
            g.fillRect(250, 40, 300, 20);

            g.setColor(Color.GREEN);
            int healthBarWidth = (int) (boss.getHealth() * 1.5);
            g.fillRect(250, 40, healthBarWidth, 20);

            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 20));
            g.drawString("BOSS ENEMY", 360, 35);
        }
    }
}
