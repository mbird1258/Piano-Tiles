package backend.events;
import backend.events.inputs.InputState;
import backend.song.Note;
public class TimingManager {
    private Note note;
    
    public TimingManager(Note firstNote) {
        this.note = firstNote;
    }

    public void update(float time, InputState inputState) {
        note.update(time);
        
        // TODO: scoring mechanism

        if (note.finished() && 
                (inputState == InputState.RELEASE || 
                inputState == InputState.UP)) {
            note = null; // TODO: get next note for lane
        }
    }
}
