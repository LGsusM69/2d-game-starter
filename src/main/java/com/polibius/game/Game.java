package com.polibius.game;

import com.polibius.main.MainFrame;

public class Game {
    GamePanel gamePanel;
    GameLoop gameLoop;
    AssetManager assetManager;

    public Game(MainFrame mainFrame) {
        gamePanel = new GamePanel();
        gameLoop = new GameLoop(this);
        mainFrame.add(gamePanel);
        gameLoop.startGameThread();
    }
    public int update() {
        gamePanel.update();
        return 1;
    }
}
