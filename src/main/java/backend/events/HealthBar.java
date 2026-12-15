package backend.events;

public class HealthBar {
    private final double drainRate;
    private final double gainPerScore;
    private double lastUpdateTime;
    private double health;

    public HealthBar(double drainRate, double gainPerScore) {
        this.drainRate = drainRate;
        this.gainPerScore = gainPerScore;
        this.lastUpdateTime = 0;
        this.health = 1;
    }

    public void update(double time, double score) {
        health = Math.clamp(health - drainRate * (time - lastUpdateTime) + gainPerScore * (score), 0, 1);
        lastUpdateTime = time;
    }

    public double getHealth() {
        return health;
    }

    public boolean dead() {
        return health == 0;
    }
}
