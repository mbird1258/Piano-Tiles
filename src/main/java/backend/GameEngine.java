package backend;

import java.nio.file.Path;
import java.util.List;

import backend.events.EventManager;
import backend.events.HealthBar;
import backend.events.inputs.InputEvent;
import backend.events.score.Scorer;
import backend.song.Beatmap;
import backend.song.SongReader;
import backend.utils.AudioPlayer;
import backend.utils.Clock;
import backend.utils.Settings;

public class GameEngine {
    private final AudioPlayer audioPlayer;
    private final Clock clock;
    private final HealthBar healthbar;
    private final EventManager eventManager;
    private final Beatmap beatmap;

    public GameEngine(Path beatmapFile, Path songFile, Scorer scorer) {
        beatmap = SongReader.readFile(beatmapFile);

        if (beatmap.beatmap().size() != Settings.laneKeys().size()) {
            throw new RuntimeException("Beatmap lane count & # inputs mismatch");
        }

        this.audioPlayer = new AudioPlayer(songFile);
        this.clock = new Clock(audioPlayer);
        this.healthbar = new HealthBar(beatmap.lifeDrainRate() * Settings.lifeDrainModifier(),
                beatmap.lifeGainPerScore() * Settings.lifeGainModifier());
        this.eventManager = new EventManager(0, Settings.laneKeys(), new Beatmap(beatmap), scorer, healthbar);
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
