package backend.events.score;

public interface Scorer {
    double score(double t1, double t2, double interval, double modifier);
}
