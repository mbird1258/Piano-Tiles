package backend.events.score;

public interface Scorer {
    float score(float t1, float t2, float interval);
}
