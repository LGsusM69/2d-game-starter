package com.polibius.game;

import com.polibius.entities.Player;

import java.awt.image.BufferedImage;
import java.util.Map;

public class Animation {
    int amountOfFrames;
    BufferedImage[] frames;
    int row, column;

    public Animation() {
    }
    public Animation(int amountOfFrames, BufferedImage[] frames) {
        this.amountOfFrames = amountOfFrames;
        this.frames = frames;
    }
    public BufferedImage getFrame(int index) {
        return frames[index];
    }

    public int getAmountOfFrames() {
        return amountOfFrames;
    }
}
