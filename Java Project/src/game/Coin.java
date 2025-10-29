package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

import javax.swing.Timer;

public class Coin extends DynamicBody { //Will be making bullet as a movable physical objects
    private static final float COIN_RADIUS = 1f; //The size of the coin

    public Coin(World world) {
        super(world);

        // Coin shape
        Shape coinShape = new CircleShape(COIN_RADIUS);
        SolidFixture coinFixture = new SolidFixture(this, coinShape);
        this.addImage(new BodyImage("data/coin.gif", 2)); // Set coin image (adjust size if needed)

//Used AI to understand and help me on how to position and cause the shape of the coin to fall as well as using a timer for when an item is in existence This helped me understand the perfect commands that can be used as collectables.

        // Positioning of the coin fall
        float xPosition = (float)(Math.random() * 15 - 7); //
        setPosition(new Vec2(xPosition, 15));

        // Sets a timer so after 2 seconds the coin disappears
        new Timer(5000, e -> this.destroy()).start();
    }
}
