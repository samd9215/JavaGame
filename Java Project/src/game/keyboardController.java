package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

//Keyboard inputs for player
class KeyboardController extends KeyAdapter implements StepListener {
    private final DynamicBody player;
    private final JavaGame game;
    private static final float SPEED = 5f;
    private static final float JUMP_SPEED = 10f;
    private boolean left, right;

    public KeyboardController(DynamicBody player, JavaGame game) {
        this.player = player;
        this.game = game;
        player.getWorld().addStepListener(this);
    }

    //Keyboard controls and movements
    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_LEFT) {
            left = true;
        } else if (key == KeyEvent.VK_RIGHT) {
            right = true;
        } else if (key == KeyEvent.VK_SPACE) { // If player presses the key to jump
            if (player.getLinearVelocity().y == 0) {
                player.setLinearVelocity(new Vec2(player.getLinearVelocity().x, JUMP_SPEED));
            }
        } else if (key == KeyEvent.VK_Q) { // If player presses the key to shoot bullet
            Bullet bullet = new Bullet(player.getWorld(), player.getPosition().add(new Vec2(0, 2)));

            bullet.addCollisionListener(new CollisionListener() {
                @Override
                public void collide(CollisionEvent event) {
                    if (event.getOtherBody() instanceof Enemy) {
                        event.getOtherBody().destroy();
                        game.addScore(10);
                    }
                }
            });
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_LEFT) {
            left = false;
        } else if (key == KeyEvent.VK_RIGHT) {
            right = false;
        }
    }
//AI use helped my controls when using the keyboard
    @Override
    public void preStep(StepEvent stepEvent) {
        float vx = 0;
        if (left) {
            vx = -SPEED;
        } else if (right) {
            vx = SPEED;
        }
        player.setLinearVelocity(new Vec2(vx, player.getLinearVelocity().y));
    }

    @Override
    public void postStep(StepEvent stepEvent) {
    }
}


