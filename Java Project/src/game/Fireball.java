package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

import javax.swing.Timer;

public class Fireball extends DynamicBody {
    private static final float POTION_RADIUS = 3f; // Size of the fireball

    public Fireball(World world) {
        super(world);

        // Shape creation of the fireball
        Shape potionShape = new CircleShape(POTION_RADIUS);
        SolidFixture potionFixture = new SolidFixture(this, potionShape);
        this.addImage(new BodyImage("data/fireball.gif", 2)); // Sets the image of the fireball

        // Creates a random loop of positions for which the fireball drops
        float xPosition = (float)(Math.random() * 15 - 7);
        setPosition(new Vec2(xPosition, 15));

        // Sets the timer so after 4 seconds, the fireball will disappear
        new Timer(5000, e -> this.destroy()).start();
    }
}