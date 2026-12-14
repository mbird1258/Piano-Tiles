package backend.events.inputs;

import java.util.List;

public class InputManager {
    private final String key;
    private InputEvent lastInputEvent;

    public InputManager(double time, String key) {
        this.key = key;
        lastInputEvent = new InputEvent(time, key, InputEvent.State.UP);
    }

    public void update(List<InputEvent> events) {
        for (InputEvent event : events) {
            if (event.key().equals(key) && event.time() > lastInputEvent.time()) {
                lastInputEvent = event;
            }
        }
    }

    public void update(double maxTime, List<InputEvent> events) {
        for (InputEvent event : events) {
            if (event.key().equals(key) &&
                    event.time() > lastInputEvent.time() &&
                    event.time() < maxTime) {
                lastInputEvent = event;
            }
        }
    }

    public InputEvent getLast() {
        return lastInputEvent;
    }
}
