package backend.song.note;

import backend.events.inputs.InputManager;
import backend.events.score.Scorer;

public abstract sealed class Note permits ShortNote, LongNote {
    protected final double startTime;
    protected final double endTime;

    protected Note(double startTime, double endTime) {
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public double getStartTime() {
        return startTime;
    }

    public double getEndTime() {
        return endTime;
    }

    public abstract Note copy();

    public abstract double getCheckTime();

    public abstract double judgeScore(InputManager inputManager, Scorer scorer);

    public abstract void increment();

    public abstract boolean finished();
}
