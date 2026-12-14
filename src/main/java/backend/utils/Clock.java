package backend.utils;

public class Clock {
    private final long startTime;

    public Clock() {
        startTime = System.nanoTime();
    }

    public double getTime() {
        return (System.nanoTime() - startTime) * 1e-9;
    }
}
