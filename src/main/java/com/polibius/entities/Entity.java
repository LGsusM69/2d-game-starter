package com.polibius.entities;

import com.polibius.game.AssetManager;

public abstract class Entity {

    public int x, y;
    public float speed;
    private AssetManager assetManager;

    public Entity() {
        assetManager = new AssetManager();
    }

    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }

    public abstract float getCenterX();
    public abstract float getCenterY();
}
