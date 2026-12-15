package backend.song.note;

public final class ShortNote extends Note {
    private final double judgeInterval;
    private boolean hit;

    public ShortNote(double startTime, double endTime, double judgeInterval) {
        super(startTime, endTime);

        this.judgeInterval = judgeInterval;
        this.hit = false;
    }

    public double getJudgeTime() {
        return startTime;
    }

    public double getJudgeInterval() {
        return judgeInterval;
    }

    public void increment() {
        hit = true;
    }

    public boolean finished() {
        return hit;
    }

    public double getScoreModifier() {
        return 1;
    }
}
