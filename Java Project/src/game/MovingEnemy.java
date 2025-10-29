package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

//Enemy's movement
public class MovingEnemy extends Walker {
    private static final Shape enemyShape = new BoxShape(1, 1);
    private static final BodyImage enemyImage = new BodyImage("data/enemy1.gif", 2);
    private boolean movingUp = true;

    public MovingEnemy(World world, Vec2 position) {
        super(world, enemyShape);
        addImage(enemyImage);
        setPosition(position);

        // Starts a forever loop for the enemies' movement (AI Use - need to understand how I use loops to control th movements of the enemy and other collectables).
        world.addStepListener(new StepListener() {
            @Override
            public void preStep(StepEvent e) {
                Vec2 velocity = getLinearVelocity();
                if (movingUp) {
                    setLinearVelocity(new Vec2(velocity.x, 2));
                    if (getPosition().y >= 6) {
                        movingUp = false;
                    }
                } else {
                    setLinearVelocity(new Vec2(velocity.x, -2));
                    if (getPosition().y <= 2) {
                        movingUp = true;
                    }
                }
            }

            @Override
            public void postStep(StepEvent e) {}
        });
    }
}
