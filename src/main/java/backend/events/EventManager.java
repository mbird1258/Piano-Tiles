package backend.events;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import backend.events.score.Scorer;
import backend.FrameState;
import backend.events.healthbar.HealthBar;
import backend.events.inputs.InputEvent;
import backend.song.Beatmap;
import backend.utils.Settings;

public class EventManager {
    private final HealthBar healthBar;
    private final List<TimingManager> laneTimingManagers;
    private FrameState state;
    private double score;

    public EventManager(double time, List<String> laneKeys, Beatmap song, Scorer scorer, HealthBar healthBar) {
        laneTimingManagers = IntStream.range(0, laneKeys.size())
                .mapToObj(lane -> new TimingManager(time, laneKeys.get(lane), song.beatmap().get(lane), scorer,
                        Settings.inputCostMult() * song.inputCost()))
                .collect(Collectors.toCollection(ArrayList::new));

        this.healthBar = healthBar;
        this.score = 0;
    }

    public void update(double time, List<InputEvent> inputEvents) {
        for (TimingManager timingManager : laneTimingManagers) {
            score += timingManager.update(time, inputEvents);
        }

        laneTimingManagers.removeIf(manager -> manager.finished());

        healthBar.update(time, score);

        boolean finished = laneTimingManagers.size() == 0;

        state = new FrameState(score, healthBar.getHealth(), healthBar.dead(), finished);
    }

    public FrameState getState() {
        return state;
    }
}
