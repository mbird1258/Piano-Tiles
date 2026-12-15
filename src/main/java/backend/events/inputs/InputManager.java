package backend.events.inputs;

import java.util.List;

public class InputManager {
    private final String key;
    private InputEvent lastInputEvent;
    private InputEvent lastInputEventUp;
    private InputEvent lastInputEventDown;

    public InputManager(double time, String key) {
        this.key = key;
        lastInputEvent = new InputEvent(time, key, InputEvent.State.UP);
        lastInputEventUp = new InputEvent(time, key, InputEvent.State.UP);
        lastInputEventDown = null;
    }

    public void update(List<InputEvent> events) {
        for (InputEvent event : events) {
            if (event.key().equals(key) && event.time() > lastInputEvent.time()) {
                lastInputEvent = event;

                if (event.state().equals(InputEvent.State.UP)) {
                    lastInputEventUp = event;
                } else {
                    lastInputEventDown = event;
                }
            }
        }
    }

    public void update(double maxTime, List<InputEvent> events) {
        for (InputEvent event : events) {
            if (event.key().equals(key) &&
                    event.time() > lastInputEvent.time() &&
                    event.time() < maxTime) {
                lastInputEvent = event;

                if (event.state().equals(InputEvent.State.UP)) {
                    lastInputEventUp = event;
                } else {
                    lastInputEventDown = event;
                }
            }
        }
    }

    public InputEvent getLast() {
        return lastInputEvent;
    }

    public InputEvent getLastUp() {
        return lastInputEventUp;
    }

    public InputEvent getLastDown() {
        return lastInputEventDown;
    }
}
