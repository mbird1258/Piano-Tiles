package backend.events.inputs;

public record InputEvent(float time, String key, State state) {
    public enum State {
        UP, DOWN
    }
}
