package game;

import city.cs.engine.*;
import javax.swing.Timer;
import org.jbox2d.common.Vec2;

public class Bullet extends DynamicBody {
    private static final float BULLET_RADIUS = 1.5f;
    private static final float BULLET_VELOCITY = 15f;

    public Bullet(World world, Vec2 position) {
        super(world);

        Shape bulletShape = new CircleShape(BULLET_RADIUS);
        new SolidFixture(this, bulletShape);
        this.addImage(new BodyImage("data/bullet.png", 2));

        this.setPosition(position);
        this.setGravityScale(0);

        // Bullet will need to shoot up
        Vec2 velocity = new Vec2(0, BULLET_VELOCITY);
        setLinearVelocity(velocity);

        // Bullet to disappear after 2 seconds
        new Timer(2000, e -> this.destroy()).start();
    }
}
