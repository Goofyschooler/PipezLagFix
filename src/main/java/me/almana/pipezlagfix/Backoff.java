package me.almana.pipezlagfix;

public final class Backoff {

    private Backoff() {
    }

    public static int nextDelay(int currentDelay, int baseDelay, int maxDelay) {
        if (currentDelay <= 0) {
            return Math.min(baseDelay, maxDelay);
        }
        if (currentDelay >= maxDelay || currentDelay > maxDelay >> 1) {
            return maxDelay;
        }
        return currentDelay << 1;
    }
}
