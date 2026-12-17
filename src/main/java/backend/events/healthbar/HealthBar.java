package backend.events.healthbar;

public interface HealthBar {
    public void update(double time, double score);

    public double getHealth();

    public boolean dead();
}
