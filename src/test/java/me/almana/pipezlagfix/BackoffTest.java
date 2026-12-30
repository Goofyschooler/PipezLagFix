package me.almana.pipezlagfix;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BackoffTest {

    @Test
    void increasesExponentiallyAndStopsAtMaximum() {
        assertEquals(2, Backoff.nextDelay(0, 2, 32));
        assertEquals(4, Backoff.nextDelay(2, 2, 32));
        assertEquals(8, Backoff.nextDelay(4, 2, 32));
        assertEquals(16, Backoff.nextDelay(8, 2, 32));
        assertEquals(32, Backoff.nextDelay(16, 2, 32));
        assertEquals(32, Backoff.nextDelay(32, 2, 32));
    }

    @Test
    void capsInitialDelayWhenBaseExceedsMaximum() {
        assertEquals(8, Backoff.nextDelay(0, 16, 8));
    }

    @Test
    void capsNonPowerOfTwoProgression() {
        assertEquals(10, Backoff.nextDelay(6, 3, 10));
    }
}
