package backend.song;
public class LongNote extends Note {
    private final int hits;
    
    public LongNote(int lane, double t0, double t1, int hits) {
        super(lane, t0, t1);
        this.hits = hits;
    }
}
