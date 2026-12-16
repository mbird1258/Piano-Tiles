package frontend;

import java.util.ArrayList;
import java.util.List;
import java.util.function.DoubleSupplier;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.InputAdapter;

import backend.events.inputs.InputEvent;
import backend.utils.Settings;

public class InputManager extends InputAdapter {
    private final DoubleSupplier timeSupplier;
    private final List<InputEvent> eventBuffer;

    public InputManager(DoubleSupplier timeSupplier) {
        this.timeSupplier = timeSupplier;
        this.eventBuffer = new ArrayList<>();
    }

    @Override
    public boolean keyDown(int keycode) {
        double time = timeSupplier.getAsDouble() - Settings.inputDelay();
        String key = Input.Keys.toString(keycode);

        this.eventBuffer.add(new InputEvent(time, key, InputEvent.State.DOWN));

        return true;
    }

    @Override
    public boolean keyUp(int keycode) {
        double time = timeSupplier.getAsDouble() - Settings.inputDelay();
        String key = Input.Keys.toString(keycode);

        eventBuffer.add(new InputEvent(time, key, InputEvent.State.UP));

        return true;
    }

    public List<InputEvent> getEvents() {
        List<InputEvent> out = List.copyOf(eventBuffer);
        eventBuffer.clear();
        return out;
    }
}
