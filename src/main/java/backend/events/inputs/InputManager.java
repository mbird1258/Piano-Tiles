package backend.events.inputs;

import java.util.List;

public class InputManager {
    private final String key;
    private final double inputCost;
    private InputEvent lastInputEvent;
    private InputEvent lastInputEventUp;
    private InputEvent lastInputEventDown;
    private double cumulativeInputCost;

    public InputManager(double time, String key, double inputCost) {
        this.key = key;
        this.inputCost = inputCost;
        lastInputEvent = new InputEvent(time, key, InputEvent.State.UP);
        lastInputEventUp = new InputEvent(time, key, InputEvent.State.UP);
        lastInputEventDown = null;
        cumulativeInputCost = 0;
    }

    public void update(List<InputEvent> events) {
        for (InputEvent event : events) {
            if (event.key().equals(key)) {
                if (event.state().equals(InputEvent.State.DOWN)) {
                    cumulativeInputCost += inputCost;
                }

                if (event.time() > lastInputEvent.time()) {
                    lastInputEvent = event;

                    if (event.state().equals(InputEvent.State.UP)) {
                        lastInputEventUp = event;
                    } else {
                        lastInputEventDown = event;
                    }
                }
            }
        }
    }

    public double getInputCost() {
        double out = cumulativeInputCost;
        cumulativeInputCost = 0;
        return out;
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
