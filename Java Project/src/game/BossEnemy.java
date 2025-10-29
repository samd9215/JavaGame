package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;
import java.awt.*;

public class BossEnemy extends Walker implements CollisionListener {
    private static final city.cs.engine.Shape shape = new BoxShape(3, 4);
    private static final BodyImage image = new BodyImage("data/boss.png", 8);

    private int health = 200;
    private boolean movingUp = true;
    private JavaGame game;

    public BossEnemy(World world, Vec2 position, JavaGame game) {
        super(world, shape);
        addImage(image);
        setPosition(position);
        this.game = game;

        addCollisionListener(this);

        world.addStepListener(new StepListener() {
            @Override
            public void preStep(StepEvent e) {
                Vec2 velocity = getLinearVelocity();
                if (movingUp) {
                    setLinearVelocity(new Vec2(velocity.x, 2));
                    if (getPosition().y >= 10) {
                        movingUp = false;
                    }
                } else {
                    setLinearVelocity(new Vec2(velocity.x, -2));
                    if (getPosition().y <= 6) {
                        movingUp = true;
                    }
                }
            }
            @Override
            public void postStep(StepEvent e) {}
        });
    }

    @Override
    public void collide(CollisionEvent e) {
        if (e.getOtherBody() instanceof Bullet) {
            e.getOtherBody().destroy();
            takeDamage(10);
            game.addScore(10);
        }
    }

    public int getHealth() {
        return health;
    }

    private void takeDamage(int damage) {
        health -= damage;
        if (health <= 0) {
            destroy();
        }
    }
}
