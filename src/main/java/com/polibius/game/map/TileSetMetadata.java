package com.polibius.game.map;

import java.util.Map;

public class TileSetMetadata {
    public String fileName;
    public Map<String, TileCoord> floors;
    public Map<String, TileCoord> walls;

    public TileSetMetadata() {}

    public static class TileCoord {
        public int x;
        public int y;
        public TileCoord() {}
    }
}
