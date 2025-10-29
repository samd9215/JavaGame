package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class JavaGame {
    private World world;
    private Walker player;
    private int score = 0;
    private int health = 100;
    private int level = 1;

    private JLabel statsLabel;
    private JFrame frame;
    private GameView gameView;

    private List<Enemy> enemies = new ArrayList<>();
    private List<DynamicBody> coins = new ArrayList<>();
    private Timer coinTimer;
    private Timer fireballTimer;
    private BossEnemy boss;

    public JavaGame() {
        world = new World();

        // Ground
        city.cs.engine.Shape groundShape = new BoxShape(20, 1);
        StaticBody ground = new StaticBody(world);
        new SolidFixture(ground, groundShape);
        ground.setPosition(new Vec2(0f, -12f));
        ground.setFillColor(new Color(0, 0, 0, 0));
        ground.setLineColor(new Color(0, 0, 0, 0));

        // Player
        city.cs.engine.Shape playerShape = new BoxShape(1, 2);
        player = new Walker(world) {
            {
                new SolidFixture(this, playerShape);
            }
        };
        player.setPosition(new Vec2(0, -9));
        player.addImage(new BodyImage("data/player.gif", 4));

        KeyboardController controller = new KeyboardController((DynamicBody) player, this);

        gameView = new GameView(world, 800, 800);
        gameView.setLevelBackground(1);
        gameView.addKeyListener(controller);
        gameView.setFocusable(true);

        frame = new JFrame("Shoot N GO!");
        frame.add(gameView);
        statsLabel = new JLabel("Level: " + level + " | Health: " + health + "% | Score: " + score);
        statsLabel.setHorizontalAlignment(JLabel.CENTER);
        statsLabel.setFont(new Font("Arial", Font.BOLD, 16));
        frame.add(statsLabel, BorderLayout.NORTH);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.pack();
        frame.setVisible(true);

        loadLevel(1);

        // Collisions
        player.addCollisionListener(event -> {
            if (event.getOtherBody() instanceof Coin) {
                coins.remove(event.getOtherBody());
                event.getOtherBody().destroy();
                addScore(5);
            } else if (event.getOtherBody() instanceof Fireball) {
                event.getOtherBody().destroy();
                takeDamage(10);
            }
        });


        new Timer(100, e -> {
            if (level == 1 && score >= 55) nextLevel();
            else if (level == 2 && score >= 100) nextLevel();
            else if (level == 3 && score >= 240) gameCompleted();
        }).start();

        world.start();
    }

    private void loadLevel(int level) {
        this.level = level;
        this.score = 0;
        updateStats();

        gameView.setLevelBackground(level);


        for (Body body : world.getDynamicBodies()) {
            if (body instanceof Enemy || body instanceof BossEnemy || body instanceof Coin) {
                body.destroy();
            }
        }


        // Level setup
        if (level == 3) {
            boss = new BossEnemy(world, new Vec2(0, 8), this);
        } else {
            int numEnemies = (level == 2) ? 10 : 6;
            for (int i = 0; i < numEnemies; i++) {
                Enemy e = new Enemy(world, new Vec2(-6 + i * 2, 4 + (i % 2)));
                enemies.add(e);
            }
        }

        // Timers
        if (level < 3) {
            coinTimer = new Timer(2000, e -> {
                Coin c = new Coin(world);
                coins.add(c);
            });
            coinTimer.start();
        }

        int fireballInterval = (level == 3) ? 2000 : 5000;
        fireballTimer = new Timer(fireballInterval, e -> new Fireball(world));
        fireballTimer.start();
    }

    private void nextLevel() {
        world.stop();
        JOptionPane.showMessageDialog(frame, "Level " + level + " Complete!");
        if (level < 3) {
            loadLevel(level + 1);
            world.start();
        } else {
            gameCompleted();
        }
    }

    private void gameCompleted() {
        world.stop();
        JOptionPane.showMessageDialog(frame, "Game Completed! Well done!");
        System.exit(0);
    }

    public void addScore(int points) {
        score += points;
        updateStats();
    }

    public void takeDamage(int damage) {
        health -= damage;
        if (health <= 0) {
            JOptionPane.showMessageDialog(null, "Game Over! Try Again!");
            System.exit(0);
        }
        updateStats();
    }

    private void updateStats() {
        String bossHealthDisplay = (boss != null && boss.getWorld() != null)
                ? " | Boss Health: " + boss.getHealth() + "%" : "";
        statsLabel.setText("Level: " + level + " | Health: " + health + "% | Score: " + score + bossHealthDisplay);
    }

    public static void main(String[] args) {
        new JavaGame();
    }

    public int getScore() {
        return 0;
    }
}