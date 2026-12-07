package src.main.java.backend.song;
public abstract class Note {
    private final long lane;
    private final double t0;
    private final double t1;
    private boolean hit = false;

    protected Note(long lane, double t0, double t1) {
        this.lane = lane;
        this.t0 = t0;
        this.t1 = t1;
    }

    protected long lane() {return lane;}
    protected double t0() {return t0;}
    protected double t1() {return t1;}
    protected boolean getHit() {return hit;}

    protected void setHit() {hit = true;}
}
