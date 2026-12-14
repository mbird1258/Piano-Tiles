package backend.events;

import java.util.List;

import backend.events.inputs.InputEvent;
import backend.events.inputs.InputManager;
import backend.events.score.Scorer;
import backend.song.note.Note;

public class TimingManager {
    private final List<Note> noteLane;
    private final InputManager inputManager;
    private Note note;
    private int noteIndex;
    private Scorer scorer;

    public TimingManager(float time, String key, List<Note> noteLane, Scorer scorer) {
        this.noteLane = noteLane;
        this.note = noteLane.get(0);
        this.noteIndex = 0;
        inputManager = new InputManager(time, key);
        this.scorer = scorer;
    }

    public float update(float time, List<InputEvent> inputEvents) {
        float score = 0;

        while (note != null && time > note.getCheckTime()) {
            inputManager.update(note.getCheckTime(), inputEvents);
            InputEvent inputEvent = inputManager.getLast();

            if (inputEvent.state() == InputEvent.State.DOWN) {
                score += scorer.score(inputEvent.time(), note.getJudgeTime(), note.getJudgeInterval());
            }

            if (note.finished()) {
                incrementNote();
            }
        }

        return score;
    }

    private void incrementNote() {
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
