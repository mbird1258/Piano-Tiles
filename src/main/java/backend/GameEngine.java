package backend;

import java.util.List;

import backend.events.EventManager;
import backend.events.healthbar.HealthBar;
import backend.events.inputs.InputEvent;
import backend.events.score.Scorer;
import backend.song.Beatmap;
import backend.utils.AudioPlayer;
import backend.utils.Settings;
import backend.utils.clock.Clock;

public class GameEngine {
    private final AudioPlayer audioPlayer;
    private final Clock clock;
    private final EventManager eventManager;
    private final Beatmap beatmap;

    public GameEngine(Beatmap beatmap, Scorer scorer, AudioPlayer audioPlayer, Clock clock, HealthBar healthBar) {
        if (beatmap.beatmap().size() != Settings.laneKeys().size()) {
            throw new RuntimeException("Beatmap lane count & # inputs mismatch");
        }

        this.beatmap = beatmap;
        this.audioPlayer = audioPlayer;
        this.clock = clock;

        this.eventManager = new EventManager(0, Settings.laneKeys(), new Beatmap(this.beatmap), scorer, healthBar);
    }

    public void start() {
        audioPlayer.play();
    }

    public void update(List<InputEvent> inputEvents) {
        double time = clock.getTime();

        eventManager.update(time, inputEvents);
    }

    public Beatmap getBeatmap() {
        return beatmap;
    }

    public FrameState getState() {
        return eventManager.getState();
    }

    public double getTime() {
        return clock.getTime();
    }
}
