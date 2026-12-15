package backend.song.note;

import backend.events.inputs.InputEvent;
import backend.events.inputs.InputManager;
import backend.events.score.Scorer;
import backend.utils.Settings;

public final class ShortNote extends Note {
    private final double judgeInterval;
    private boolean hit;

    public ShortNote(double startTime, double endTime, double judgeInterval) {
        super(startTime, endTime);

        this.judgeInterval = judgeInterval;
        this.hit = false;
    }

    public ShortNote copy() {
        return new ShortNote(this.startTime, this.endTime, this.judgeInterval);
    }

    public double getCheckTime() {
        return startTime + judgeInterval;
    }

    public double judgeScore(InputManager inputManager, Scorer scorer) {
        InputEvent lastDown = inputManager.getLastDown();

        if (lastDown == null) {
            return 0;
        }

        if (lastDown.time() >= startTime - judgeInterval) {
            return scorer.score(lastDown.time(), startTime, judgeInterval, 1);
        } else {
            return 0;
        }
    }

    public void increment() {
        hit = true;
    }

    public boolean finished() {
        return hit;
    }
}
