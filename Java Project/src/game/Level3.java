package game;

import org.jbox2d.common.Vec2;

public class Level3 extends GameLevel {
    private BossEnemy boss;

    public Level3(JavaGame game) {
        super(game);
        boss = new BossEnemy(this, new Vec2(0, 8), game);
    }

    public BossEnemy getBoss() {
        return boss;
    }

    @Override
    public boolean isCompleted() {
        return game.getScore() >= 240;
    }
}
