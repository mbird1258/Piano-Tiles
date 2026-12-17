package backend.events.healthbar;

public class cuspHealthBar implements HealthBar {
    private final double drainRate;
    private final double gainPerScore;
    private double lastUpdateTime;
    private double lastUpdateScore;
    private double health;

    public cuspHealthBar(double drainRate, double gainPerScore) {
        this.drainRate = drainRate;
        this.gainPerScore = gainPerScore;
        this.lastUpdateTime = 0;
        this.lastUpdateScore = 0;
        this.health = 1;
    }

    public void update(double time, double score) {
        health = Math.clamp(health - drainRate * (time - lastUpdateTime) + gainPerScore * (score - lastUpdateScore), 0,
                1);
        lastUpdateTime = time;
        lastUpdateScore = score;
    }

    public double getHealth() {
        return health;
    }

    public boolean dead() {
        return health == 0;
    }
}
