package backend.song;

public class Note {
    private final double startTime;
    private final double endTime;
    private double nextHitTime;
    private int hits; // hits are interpolated inclusive of startTime and exclusive of endTime
    private int frameHits;

    public Note(double startTime, double endTime, int hits) {
        this.startTime = startTime;
        this.endTime = endTime;
        this.nextHitTime = startTime;
        this.hits = hits;
    }

    public void update(float time) {
        frameHits = 0;

        while (time > nextHitTime && hits > 0) {
            nextHitTime += (endTime - startTime) / hits;
            hits -= 1;
            frameHits += 1;
        }
    }

    public int getFrameHits() {
        return frameHits;
    }

    public boolean finished() {
        return hits == 0;
    }
}
