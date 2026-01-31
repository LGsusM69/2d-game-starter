package com.polibius.entities;

import com.polibius.game.Animation;
import com.polibius.game.AssetManager;
import com.polibius.game.GamePanel;
import com.polibius.input.KeyHandler;

import java.awt.*;
import java.awt.image.BufferedImage;

public class Player extends Entity {

    public enum Action{IDLE, WALK, RUN}
    public Action state;
    public enum Direction{NORTH, SOUTH, EAST, WEST,
        NORTH_EAST, NORTH_WEST, SOUTH_EAST, SOUTH_WEST}
    private Direction facing;

    private int frameIndexX, frameIndexY;
    private int frame;
    private int updateCounter;
    private Animation animation;
    private int spriteSize = 64;

    GamePanel gP;
    KeyHandler kH;
    AssetManager assetManager;

    public Player(GamePanel gP, KeyHandler kH, AssetManager assetManager) {
        super();
        this.gP = gP;
        this.kH = kH;
        this.assetManager = assetManager;

        setDefaultValues();

    }

    public void setDefaultValues() {
        x = 100;
        y = 100;
        speed = 4f;
        state = Action.IDLE;
        facing = Direction.SOUTH;
        animation = assetManager.getPlayerAnimation(state, facing);
        updateCounter = 0;
        frame = 0;
        frameIndexX = 0;
        frameIndexY = 0;

    }

    public float getCenterX() {
        return x + spriteSize / 2;
    }
    public float getCenterY() {
        return y + spriteSize / 2;
    }

    public void update() {
        updateCounter++;
        if(updateCounter > 4) {
            updateCounter = 0;
            frame++;
            if(frame >= animation.getAmountOfFrames()) frame = 0;
        }
        double dx = 0, dy = 0;
        if (kH.leftPressed) dx -= 1;
        if (kH.rightPressed) dx += 1;
        if (kH.upPressed)    dy -= 1;
        if (kH.downPressed)  dy += 1;

        // update facing ONLY if moving
        if (dx != 0 || dy != 0) {
            state = Action.WALK;
            if (dx == 0 && dy < 0) facing = Direction.NORTH;
            else if (dx == 0 && dy > 0) facing = Direction.SOUTH;
            else if (dx > 0 && dy == 0) facing = Direction.EAST;
            else if (dx < 0 && dy == 0) facing = Direction.WEST;
            else if (dx > 0 && dy < 0) facing = Direction.NORTH_EAST;
            else if (dx < 0 && dy < 0) facing = Direction.NORTH_WEST;
            else if (dx > 0 && dy > 0) facing = Direction.SOUTH_EAST;
            else if (dx < 0 && dy > 0) facing = Direction.SOUTH_WEST;
        } else{state = Action.IDLE;}


        double len = Math.hypot(dx, dy);
        if (len != 0) {
            dx /= len;
            dy /= len;
        }

        x += dx * speed;
        y += dy * speed;

        animation = assetManager.getPlayerAnimation(state, facing);

    }

    public void draw(Graphics2D g2) {
        BufferedImage frame = animation.getFrame(this.frame);
        g2.drawImage(frame,(int) x,(int) y,spriteSize* gP.getScale(),spriteSize*gP.getScale(), null);
        showHitBox(g2);
    }

    private void showHitBox(Graphics2D g2) {
        g2.setColor(Color.blue);
        g2.drawOval(x + spriteSize* gP.getScale()/2 -32,y + spriteSize* gP.getScale()/2 -54,64,108);
        g2.drawRect(x, y, spriteSize* gP.getScale(), spriteSize* gP.getScale());
        g2.setColor(Color.red);
        g2.drawRect(x + 100, y + 68, spriteSize-8, 54 * 2);
    }

}
