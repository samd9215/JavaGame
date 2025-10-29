package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

// Characteristics of the player (a subclass will be used)
public class Player extends Walker {
    private static final Shape playerShape = new BoxShape(1, 2);
    private static final BodyImage playerImage = new BodyImage("data/player.gif", 4);

    private int health;

    public Player(World world) {
        super(world, playerShape);
        this.addImage(playerImage);
        this.setPosition(new Vec2(0, -9));
        this.health = 100; // 100% health must be shown and maintained
    }

    //Player's health (Setters and Getters)
    public void takeDamage(int damage) {
        health -= damage;
        if (health <= 0) {
            System.out.println("Game Over!");
            System.exit(0);
        }
    }


    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = Math.max(0, health);
    }
}
