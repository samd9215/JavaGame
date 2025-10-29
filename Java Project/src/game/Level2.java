package game;

import org.jbox2d.common.Vec2;

public class Level2 extends GameLevel {
    public Level2(JavaGame game) {
        super(game);
        for (int i = 0; i < 10; i++) {
            new Enemy(this, new Vec2(-6 + i * 2, 4 + (i % 2)));
        }
    }

    @Override
    public boolean isCompleted() {
        return game.getScore() >= 100;
    }
}
