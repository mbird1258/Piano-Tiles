package backend.events;
import java.util.List;
import backend.events.inputs.InputState;
import backend.song.Note;
public class TimingManager {
    private final Note[] nextNotes;
    
    public TimingManager() {
        nextNotes = null; // TODO: Initialize nextNotes
    }

    public void update(float time, List<InputState> inputStates) {
        for (int lane = 0; lane<nextNotes.length; lane++) {
            Note note = nextNotes[lane];
            
            note.update(time);
            
            // TODO: scoring mechanism

            if (note.finished() && 
                   (inputStates.get(lane) == InputState.RELEASE || 
                    inputStates.get(lane) == InputState.UP)) {
                nextNotes[lane] = null; // TODO: get next note for lane
            }
        }
    }
}
