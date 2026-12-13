package backend.events.inputs;
import java.util.List;
public class InputManager {
    private final String key;
    private InputState state;
    
    public InputManager(String key) {
        this.key = key;
        this.state = InputState.UP;
    }
    
    public void update(List<String> keyPresses) {
        if (keyPresses.contains(key)) {
            switch (state) {
                case InputState.PRESS:
                    this.state = InputState.DOWN;
                case InputState.DOWN:
                    this.state = InputState.DOWN;
                case InputState.RELEASE:
                    this.state = InputState.PRESS;
                case InputState.UP:
                    this.state = InputState.PRESS;
            }
        } else {
            switch (state) {
                case InputState.PRESS:
                    this.state = InputState.RELEASE;
                case InputState.DOWN:
                    this.state = InputState.RELEASE;
                case InputState.RELEASE:
                    this.state = InputState.UP;
                case InputState.UP:
                    this.state = InputState.UP;
            }
        }
    }

    public InputState getState() {
        return state;
    }
}
