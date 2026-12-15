package backend.song.note;

import backend.events.inputs.InputEvent;
import backend.events.inputs.InputManager;
import backend.events.score.Scorer;
import backend.utils.Settings;

public final class LongNote extends Note {
    private final double judgeInterval;
    private final int hits;
    private int hitIndex;

    public LongNote(double startTime, double endTime, double judgeInterval, int hits) {
        super(startTime, endTime);

        this.judgeInterval = judgeInterval;
        this.hits = hits;
        this.hitIndex = 0;
    }

    public LongNote copy() {
        return new LongNote(this.startTime, this.endTime, this.judgeInterval, this.hits);
    }

    public double getCheckTime() {
        if (hitIndex == 0) {
            return startTime + judgeInterval;
        } else {
            return startTime + (double) hitIndex / (hits - 1) * (endTime - startTime);
        }
    }

    public double judgeScore(InputManager inputManager, Scorer scorer) {
        InputEvent lastDown = inputManager.getLastDown();
        InputEvent last = inputManager.getLast();

        if (lastDown == null) {
            return 0;
        }

        if (hitIndex == 0) {
            if (lastDown.time() >= startTime - judgeInterval) {
                return scorer.score(lastDown.time(), startTime, judgeInterval, 1);
            } else {
                return 0;
            }
        } else {
            if (last.state() == InputEvent.State.DOWN && last.time() >= startTime - judgeInterval
                    && last.time() <= startTime + judgeInterval) {
                return scorer.score(last.time(), last.time(), judgeInterval, 0.2); // return 0.2*'perfect hit' score
            } else {
                return 0;
            }
        }
    }

    public void increment() {
        hitIndex++;
    }

    public boolean finished() {
        return hitIndex == hits;
    }
}
