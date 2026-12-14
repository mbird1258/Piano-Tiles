package backend.song.note;

public abstract class Note {
    protected final double startTime;
    protected final double endTime;

    public Note(double startTime, double endTime) {
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public abstract double getJudgeTime();

    public abstract double getJudgeInterval();

    public double getCheckTime() {
        return getJudgeTime() + getJudgeInterval();
    };

    public abstract void increment();

    public abstract boolean finished();

    public abstract double getScoreModifier();
}
