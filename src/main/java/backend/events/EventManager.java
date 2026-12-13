package backend.events;

import java.util.ArrayList;
import java.util.List;

import backend.events.inputs.InputManager;
import backend.song.Beatmap;

public class EventManager {
    private final List<InputManager> laneInputManagers;
    private final List<TimingManager> laneTimingManagers;
    private final ArrayList<Integer> activeLanes;

    public EventManager(List<String> laneKeys, Beatmap song) {
        laneInputManagers = laneKeys.stream()
                .map(key -> new InputManager(key))
                .toList();

        laneTimingManagers = song.getBeatmap().stream()
                .map(noteLane -> new TimingManager(noteLane))
                .toList();

        activeLanes = new ArrayList<>(laneKeys.size());
        for (int i = 0; i < laneKeys.size(); i++) {
            activeLanes.add(i);
        }
    }

    public void update(List<String> keyPresses, float time) {
        for (int lane : activeLanes) {
            InputManager inputManager = laneInputManagers.get(lane);
            TimingManager timingManager = laneTimingManagers.get(lane);

            inputManager.update(keyPresses);
            timingManager.update(time, inputManager.getState());

            if (timingManager.terminated()) {
                activeLanes.remove(Integer.valueOf(lane));
            }
        }
    }

    public boolean finished() {
        return activeLanes.size() == 0;
    }
}
