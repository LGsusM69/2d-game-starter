package com.polibius.game.map;

public class Camera {
    public int x, y, width, height;

    public Camera() {
        setDefaults();
    }

    public void follow(float x, float y) {}

    private void setDefaults() {
        x = 0;
        y = 0;
        width = 16;
        height = 9;
    }
}