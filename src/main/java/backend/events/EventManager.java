package backend.events;

import java.util.List;
import java.util.stream.IntStream;

import backend.events.score.Scorer;
import backend.events.inputs.InputEvent;
import backend.song.Beatmap;

public class EventManager {
    private List<TimingManager> laneTimingManagers;

    public EventManager(float time, List<String> laneKeys, Beatmap song, Scorer scorer) {
        laneTimingManagers = IntStream.range(0, laneKeys.size())
                .mapToObj(lane -> new TimingManager(time, laneKeys.get(lane), song.beatmap().get(lane), scorer))
                .toList();
    }

    public float update(float time, List<InputEvent> inputEvents) {
        float score = 0;

        for (TimingManager timingManager : laneTimingManagers) {
            score += timingManager.update(time, inputEvents);

            if (timingManager.finished()) {
                laneTimingManagers.remove(timingManager);
            }
        }

        return score;
    }

    public boolean finished() {
        return laneTimingManagers.size() == 0;
    }
}
