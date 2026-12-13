package backend.events;

import java.util.List;

import backend.events.inputs.InputState;
import backend.song.Note;

public class TimingManager {
    private final List<Note> noteLane;
    private Note note;
    private int noteIndex;
    private int frameHits;

    public TimingManager(List<Note> noteLane) {
        this.noteLane = noteLane;
        this.note = noteLane.get(0);
        this.noteIndex = 0;
    }

    public void update(float time, InputState inputState) {
        note.update(time);

        if (inputState != InputState.UP) {
            frameHits = note.getFrameHits();
        } else {
            frameHits = 0;
        }

        if (note.finished() && inputState != InputState.DOWN) {
            noteIndex += 1;
            if (noteIndex >= noteLane.size()) {
                note = null;
            } else {
                note = noteLane.get(noteIndex);
            }
        }
    }

    public boolean terminated() {
        if (note == null) {
            return true;
        }
        return false;
    }

    public int getFrameHits() {
        return frameHits;
    }
}
