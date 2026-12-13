package backend.song;
public class Note {
    private final double startTime;
    private final double endTime;
    private double nextHitTime;
    private int hits; // hits are interpolated inclusive of startTime and exclusive of endTime

    public Note(double startTime, double endTime, int hits) {
        this.startTime = startTime;
        this.endTime = endTime;
        this.nextHitTime = startTime;
    }

    public void update(float time) {
        if (time > nextHitTime) {
            nextHitTime += (endTime-startTime)/hits;
            hits -= 1;
        }
    }

    public boolean finished() {
        return hits == 0;
    }
}
