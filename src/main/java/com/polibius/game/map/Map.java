package com.polibius.game.map;

import com.polibius.game.GamePanel;

import java.awt.*;

public class Map {

    TileManager tileManager;

    String currentTileSet;
    TileSet tileSet;
    String[][] layout;
    Camera camera;

    public Map(TileManager tileManager) {
        this.tileManager = tileManager;
        currentTileSet = tileManager.getCurrentTileSet();
        layout = tileManager.loadLayout("1");
        System.out.println("length: ["+ layout.length + "] [" + layout[0].length + "]");
        tileSet = tileManager.getTileSet();
        camera = new Camera();

    }

    public void update() {

    }

    public void draw(Graphics2D g2) {
        for(int i = camera.y; i < camera.height; i++) {
            for(int j = camera.x; j < camera.width; j++) {
                g2.drawImage(tileSet.floors.get(layout[i][j]).sprite,4* 16 * j,4*16*i,64,64, null);
            }
        }
    }

}
