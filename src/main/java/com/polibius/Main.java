package com.polibius;

import com.polibius.game.Game;
import com.polibius.game.GamePanel;
import com.polibius.main.MainFrame;

public class Main {

    public static void main(String[] args) {
        MainFrame mainFrame = new MainFrame();
        startGame(mainFrame);
    }

    public void setup() {}

    public static void startGame(MainFrame mainFrame) {
        Game game = new Game(mainFrame);
        mainFrame.pack();
        mainFrame.setLocationRelativeTo(null);
        mainFrame.setVisible(true);
    }
}