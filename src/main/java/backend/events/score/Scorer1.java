package backend.events.score;

public class Scorer1 implements Scorer {
    private final double perfectTime;
    private final double perfectScore;

    public Scorer1(double perfectTime, double perfectScore) {
        this.perfectTime = perfectTime;
        this.perfectScore = perfectScore;
    }

    public double score(double t1, double t2, double interval, double modifier) {
        // https://www.desmos.com/calculator/wtm4xjwiqx

        if (perfectTime >= interval) {
            return modifier * perfectScore;
        }

        if (Math.abs(t2 - t1) >= interval) {
            return 0;
        }

        return modifier * perfectScore
                * (1 - Math.pow(Math.max(0, Math.abs(t2 - t1) - perfectTime) / (interval - perfectTime), 2.0 / 3));
    }
}
