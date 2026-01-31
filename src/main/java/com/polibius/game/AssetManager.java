package com.polibius.game;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.polibius.entities.Player;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class AssetManager {
    private static final ObjectMapper mapper = new ObjectMapper();
    HashMap<String, BufferedImage> playerSheets;

    Map<String, Animation> playerAnimations;

    public AssetManager() {
        playerAnimations = new HashMap<>();
        playerSheets = new HashMap<>();
        loadPlayerAnimations();
    }

    public static Map<String, AnimationMetadata> load(String resourcePath) {
        try (InputStream in = AssetManager.class.getClassLoader()
                .getResourceAsStream(resourcePath)) {

            if (in == null) {
                throw new IllegalArgumentException("Resource not found: " + resourcePath);
            }

            return mapper.readValue(
                    in, new TypeReference<Map<String, AnimationMetadata>>() {});
        } catch(IOException e) {return null;}
    }

    private void loadPlayerAnimations() {
        Map<String, AnimationMetadata> cfg =
                AssetManager.load("metadata/player.json");

        for (String actionKey : cfg.keySet()) {
            AnimationMetadata meta = cfg.get(actionKey);
            String action = actionKey;
            int numberOfFrames = meta.fps;
            BufferedImage sheet;
            try {
                sheet = ImageIO.read(Objects.requireNonNull(
                        AssetManager.class.getResource("/images/sprites/player/" + meta.fileName)
                ));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            for(Map.Entry<String, Integer> dirEntry : meta.directions.entrySet()) {
                int index = 0;
                String animationName = action + "|" + dirEntry.getKey();
                BufferedImage[] frames = new BufferedImage[numberOfFrames];
                for(int j= 0; j < (numberOfFrames) * 64; j += 64) {
                    frames[index] = sheet.getSubimage(j, dirEntry.getValue(), 64, 64);
                    index++;
                }
                Animation animation = new Animation(numberOfFrames, frames);
                playerAnimations.put(animationName, animation);
            }
        }
    }

    public Animation getPlayerAnimation(
            Player.Action state, Player.Direction facing) {
        Animation animation = playerAnimations.get(state.name() + "|" + facing.name());

        return animation;
    }
    public static class AnimationMetadata {
        public String fileName;
        public int fps;

        public Map<String, Integer> directions;

        public AnimationMetadata() {}
    }
}
