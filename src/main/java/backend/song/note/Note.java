package backend.song.note;

public abstract sealed class Note permits ShortNote, LongNote {
    protected final double startTime;
    protected final double endTime;

    public Note(double startTime, double endTime) {
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public double getStartTime() {
        return startTime;
    }

    public double getEndTime() {
        return endTime;
    }

    public abstract double getJudgeTime();

    public abstract double getJudgeInterval();

    public double getCheckTime() {
        return getJudgeTime() + getJudgeInterval();
    }

    public abstract void increment();

    public abstract boolean finished();

    public abstract double getScoreModifier();
}
