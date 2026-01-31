package com.polibius.game;

public class GameLoop implements Runnable{

    private Game game;

    private final int RENDER_RATE = 60;

    private double elapsedTime;


    Thread gameThread;

    public GameLoop(Game game) {
        this.game = game;
        elapsedTime = 0;
    }

    @Override
    public void run() {
        final long frameNs = 1_000_000_000L / RENDER_RATE;
        long next = System.nanoTime();

        while (gameThread != null) {
            game.update();

            next += frameNs;
            long remainingNs = next - System.nanoTime();

            if (remainingNs > 0) {
                try {
                    Thread.sleep(remainingNs / 1_000_000L, (int) (remainingNs % 1_000_000L));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            } else {
                // we're behind; skip sleeping, optionally clamp next
                next = System.nanoTime();
            }
        }
    }

    public void startGameThread() {
        gameThread = new Thread(this);
        gameThread.start();
    }
}
