package com.polibius.game.map;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.polibius.game.AssetManager;
import com.polibius.game.GamePanel;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;


public class TileManager {
    private static final ObjectMapper mapper = new ObjectMapper();
    private static final int SRC_TILE_SIZE = 16;
    GamePanel gP;
    String currentTileSet = "catacombs";
    TileSet tileSet;
    TileSetMetadata meta;


    public TileManager(GamePanel gP) {
        this.gP = gP;
        loadTileSet();
    }

    public void loadTileSet() {
        // Load all tileset metadata (root map: tilesetName -> TileSetMetadata)
        Map<String, TileSetMetadata> all;
        try (InputStream in = TileManager.class.getClassLoader()
                .getResourceAsStream("metadata/tilesets.json")) {

            if (in == null) throw new IllegalArgumentException("Missing resource: metadata/tilesets.json");

            all = mapper.readValue(in, new TypeReference<Map<String, TileSetMetadata>>() {});
        } catch (Exception e) {
            throw new RuntimeException("Failed to load tileset metadata JSON", e);
        }

        // Pick only the current tileset
        meta = all.get(currentTileSet);
        if (meta == null) {
            throw new IllegalArgumentException("Tileset not found: " + currentTileSet);
        }
        if (meta.fileName == null || meta.fileName.isBlank()) {
            throw new IllegalArgumentException("Missing fileName for tileset: " + currentTileSet);
        }

        // Load the tilesheet image using meta.fileName
        BufferedImage sheet;
        try {
            sheet = ImageIO.read(Objects.requireNonNull(
                    TileManager.class.getResource("/images/sprites/map/" + meta.fileName)
            ));
        } catch (Exception e) {
            throw new RuntimeException("Failed to load tilesheet: /images/sprites/map/" + meta.fileName, e);
        }

        // Build runtime tiles
        TileSet built = new TileSet();
        built.floors = buildTiles(sheet, meta.floors);
        built.walls  = buildTiles(sheet, meta.walls);

        tileSet = built;
    }

    public String[][] loadLayout(String level) {
        // If each file contains only one level, load it directly.
        // Example: src/main/resources/metadata/levels/level1.json
        LevelData data;

        try (InputStream in = TileManager.class.getClassLoader()
                .getResourceAsStream("map/layout/level" + level + ".json")) {

            if (in == null) {
                throw new IllegalArgumentException("Missing resource: metadata/levels/" + level + ".json");
            }

            data = mapper.readValue(in, LevelData.class);

        } catch (Exception e) {
            throw new RuntimeException("Failed to load level JSON: " + level, e);
        }

        if (data.floor == null || data.floor.length == 0) {
            throw new IllegalArgumentException("Level has no floor data: " + level);
        }

        // Start with floor
        int rows = data.floor.length;
        int cols = data.floor[0].length;

        String[][] merged = new String[rows][cols];
        for (int r = 0; r < rows; r++) {
            if (data.floor[r].length != cols) {
                throw new IllegalArgumentException("Non-rectangular floor in level: " + level);
            }
            System.arraycopy(data.floor[r], 0, merged[r], 0, cols);
        }

        // Overlay walls if present (if walls is [] or null, this does nothing)
        if (data.walls != null && data.walls.length > 0) {
            if (data.walls.length != rows) {
                throw new IllegalArgumentException("Walls row count mismatch in level: " + level);
            }
            for (int r = 0; r < rows; r++) {
                if (data.walls[r].length != cols) {
                    throw new IllegalArgumentException("Walls col count mismatch in level: " + level);
                }
                for (int c = 0; c < cols; c++) {
                    String w = data.walls[r][c];
                    if (w != null && !w.isBlank()) {
                        merged[r][c] = w;
                    }
                }
            }
        }

        return merged;
    }

    private Map<String, Tile> buildTiles(BufferedImage sheet, Map<String, TileSetMetadata.TileCoord> coords) {
        Map<String, Tile> out = new HashMap<>();
        if (coords == null) return out;

        for (Map.Entry<String, TileSetMetadata.TileCoord> e : coords.entrySet()) {
            String name = e.getKey();
            TileSetMetadata.TileCoord c = e.getValue();

            Tile t = new Tile();
            t.sprite = sheet.getSubimage(c.x, c.y, SRC_TILE_SIZE, SRC_TILE_SIZE);
            out.put(name, t);
        }
        return out;
    }

    public TileSet getTileSet() {
        return tileSet;
    }
    public String getCurrentTileSet() {
        return currentTileSet;
    }

    public static class LevelData {
        public String name;
        public String[][] floor;
        public String[][] walls; // <-- add this

        public LevelData() {}
    }

}
