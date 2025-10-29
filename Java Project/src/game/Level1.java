package game;

import org.jbox2d.common.Vec2;

public class Level1 extends GameLevel {
    public Level1(JavaGame game) {
        super(game);
        for (int i = 0; i < 6; i++) {
            new Enemy(this, new Vec2(-6 + i * 2, 4 + (i % 2)));
        }
    }

    @Override
    public boolean isCompleted() {
        return game.getScore() >= 55;
    }
}
