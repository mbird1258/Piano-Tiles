package backend.events;

import java.util.List;
import java.util.stream.IntStream;

import backend.events.score.Scorer;
import backend.FrameState;
import backend.events.inputs.InputEvent;
import backend.song.Beatmap;

public class EventManager {
    private final HealthBar healthBar;
    private List<TimingManager> laneTimingManagers;
    private FrameState state;

    public EventManager(double time, List<String> laneKeys, Beatmap song, Scorer scorer, HealthBar healthBar) {
        laneTimingManagers = IntStream.range(0, laneKeys.size())
                .mapToObj(lane -> new TimingManager(time, laneKeys.get(lane), song.beatmap().get(lane), scorer))
                .toList();

        this.healthBar = healthBar;
    }

    public void update(double time, List<InputEvent> inputEvents) {
        double score = 0;

        for (TimingManager timingManager : laneTimingManagers) {
            score += timingManager.update(time, inputEvents);

            if (timingManager.finished()) {
                laneTimingManagers.remove(timingManager);
            }
        }

        healthBar.update(time, score);

        state = new FrameState(score, healthBar.getHealth(), healthBar.dead());
    }

    public FrameState getState() {
        return state;
    }

    public boolean finished() {
        return laneTimingManagers.size() == 0;
    }
}
