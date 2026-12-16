package backend.events;

import java.util.List;

import backend.events.inputs.InputEvent;
import backend.events.inputs.InputManager;
import backend.events.score.Scorer;
import backend.song.note.Note;

public class TimingManager {
    private final List<Note> noteLane;
    private final InputManager inputManager;
    private final Scorer scorer;
    private Note note;
    private int noteIndex;

    public TimingManager(double time, String key, List<Note> noteLane, Scorer scorer, double inputCost) {
        this.noteLane = noteLane;
        this.note = noteLane.size() > 0 ? noteLane.get(0) : null;
        this.noteIndex = 0;
        inputManager = new InputManager(time, key, inputCost);
        this.scorer = scorer;
    }

    public double update(double time, List<InputEvent> inputEvents) {
        double score = 0;

        if (note == null) {
            return 0;
        }

        while (note != null && time >= note.getCheckTime()) {
            inputManager.update(note.getCheckTime(), inputEvents);

            score += note.judgeScore(inputManager, scorer);

            note.increment();

            if (note.finished()) {
                nextNote();
            }
        }

        inputManager.update(inputEvents);

        score -= inputManager.getInputCost();

        return score;
    }

    private void nextNote() {
        noteIndex++;
        if (noteIndex >= noteLane.size()) {
            note = null;
        } else {
            note = noteLane.get(noteIndex);
        }
    }

    public boolean finished() {
        return note == null;
    }
}
