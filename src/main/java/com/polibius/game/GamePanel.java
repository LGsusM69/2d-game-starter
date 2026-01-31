package com.polibius.game;

import com.polibius.entities.Player;
import com.polibius.game.map.Camera;
import com.polibius.game.map.TileManager;
import com.polibius.input.KeyHandler;
import com.polibius.game.map.Map;

import javax.swing.*;
import java.awt.*;

public class GamePanel extends JPanel {
    private final int ORIGINAL_TILE_SIZE = 16;
    private final int SCALE = 4;
    public final int TILE_SIZE = ORIGINAL_TILE_SIZE * SCALE;
    private final int MAX_SCREEN_COLUMN = 16;
    private final int MAX_SCREEN_ROW = 9;
    private final int SCREEN_WIDTH = TILE_SIZE * MAX_SCREEN_COLUMN;
    private final int SCREEN_HEIGHT = TILE_SIZE * MAX_SCREEN_ROW;


    private KeyHandler kH = new KeyHandler();
    private AssetManager assetManager;
    private TileManager tileManager;
    private Map map;
    private Camera camera;


    Player player;

    public GamePanel() {
        setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT));
        setDoubleBuffered(true);

        addKeyListener(kH);
        assetManager = new AssetManager();
        tileManager = new TileManager(this);
        map = new Map(tileManager);
        camera = new Camera();
        player = new Player(this, kH, assetManager);

        setFocusable(true);
        //repaint();

    }


    public void update() {
        //map.update();
        player.update();
        camera.follow(player.getCenterX(), player.getCenterY());
        repaint();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        map.draw(g2);
        player.draw(g2);
        g2.setColor(Color.green);
        g2.drawLine(492, 288, 532, 288);
        g2.drawLine(512, 268, 512, 308);
        g2.setColor(Color.red);
        g2.dispose();
    }
    public int getScale() {
        return SCALE;
    }
}

