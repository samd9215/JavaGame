package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

public abstract class GameLevel extends World {
    protected JavaGame game;
    protected Walker player;

    public GameLevel(JavaGame game) {
        this.game = game;
        this.player = createPlayer();
        createGround();
    }

    private void createGround() {
        Shape groundShape = new BoxShape(20, 1);
        StaticBody ground = new StaticBody(this);
        new SolidFixture(ground, groundShape);
        ground.setPosition(new Vec2(0f, -12f));
    }

    private Walker createPlayer() {
        Walker player = new Walker(this);
        Shape playerShape = new BoxShape(1, 2);
        new SolidFixture(player, playerShape);
        player.setPosition(new Vec2(0, -9));
        player.addImage(new BodyImage("data/player.gif", 4));
        return player;
    }

    public Walker getPlayer() {
        return player;
    }

    public abstract boolean isCompleted();

    public boolean isComplete() {
        return false;
    }
}
