package backend.events.inputs;

public record InputEvent(double time, String key, State state) {
    public enum State {
        UP, DOWN
    }
}
