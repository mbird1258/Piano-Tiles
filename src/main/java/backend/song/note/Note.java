package backend.song.note;

public abstract class Note {
    protected final double startTime;
    protected final double endTime;

    public Note(double startTime, double endTime) {
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public abstract float getJudgeTime();

    public abstract float getJudgeInterval();

    public float getCheckTime() {
        return getJudgeTime() + getJudgeInterval();
    };

    public abstract boolean finished();
}
