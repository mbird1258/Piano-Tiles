package backend.events;
import java.util.List;
import backend.events.inputs.InputManager;
public class EventManager {
    private final List<InputManager> laneInputManagers;
    private final List<TimingManager> laneTimingManagers;
    
    public EventManager(List<String> laneKeys) {
        laneInputManagers = laneKeys.stream()
                                    .map(key -> new InputManager(key))
                                    .toList();
        laneTimingManagers = null; // TODO: sort out how to generate n timing managers with the correct initial keys
    }

    public void Update(List<String> keyPresses, float time) {
        for (int lane = 0; lane < laneInputManagers.size(); lane++) {
            InputManager inputManager = laneInputManagers.get(lane);
            TimingManager timingManagers = laneTimingManagers.get(lane);

            inputManager.update(keyPresses);
            timingManagers.update(time, inputManager.getState());
        }
    }
}
