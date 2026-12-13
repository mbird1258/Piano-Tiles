package backend.events;
import java.util.List;
import backend.events.inputs.InputManager;
public class EventManager {
    private final List<InputManager> laneInputManagers;
    
    public EventManager(List<String> laneKeys) {
        laneInputManagers = laneKeys.stream()
                                    .map(key -> new InputManager(key))
                                    .toList();
    }

    public void Update(List<String> keyPresses) {
        for (InputManager inputManager : laneInputManagers) {
            inputManager.update(keyPresses);
        }
    }
}
