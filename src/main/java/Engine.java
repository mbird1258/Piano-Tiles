import java.nio.file.Path;

import backend.GameEngine;
import backend.events.healthbar.HealthBar;
import backend.events.healthbar.cuspHealthBar;
import backend.events.healthbar.infHealthBar;
import backend.events.score.Scorer;
import backend.events.score.Scorer1;
import backend.song.Beatmap;
import backend.song.SongReader;
import backend.utils.AudioPlayer;
import backend.utils.Settings;
import backend.utils.clock.AudioClock;
import backend.utils.clock.Clock;
import frontend.FrontendEngine;

public class Engine {
    public static void main(String[] args) {
        // run with ./gradlew run --args="[song] 1 1"

        Settings.readConfig(Path.of("assets/settings.csv"));

        if (args.length != 3) {
            throw new RuntimeException("invalid arguments passed (expecting [name] [scorerInd] [healthBarInd])");
        }

        String name = args[0];
        int scorerInd = Integer.parseInt(args[1]);
        int healthBarInd = Integer.parseInt(args[2]);

        Scorer scorer = switch (scorerInd) {
            case 1 -> new Scorer1(Settings.perfectTime(), Settings.perfectScore());
            default -> throw new RuntimeException("invalid scorer argument");
        };

        Path beatmapPath = Path.of(String.format("assets/beatmaps/%s.csv", name));
        Path songPath = Path.of(String.format("assets/songs/%s.wav", name));
        String assetsPath = "assets/frontend/";

        Beatmap beatmap = SongReader.readFile(beatmapPath);
        AudioPlayer audioPlayer = new AudioPlayer(songPath);
        Clock clock = new AudioClock(audioPlayer);

        HealthBar healthBar = switch (healthBarInd) {
            case 1 -> new cuspHealthBar(beatmap.lifeDrainRate() * Settings.lifeDrainModifier(),
                    beatmap.lifeGainPerScore() * Settings.lifeGainModifier());
            case 2 -> new infHealthBar(beatmap.lifeDrainRate() * Settings.lifeDrainModifier(),
                    beatmap.lifeGainPerScore() * Settings.lifeGainModifier());
            default -> throw new RuntimeException("invalid health bar argument");
        };

        GameEngine backend = new GameEngine(beatmap, scorer, audioPlayer, clock, healthBar);

        FrontendEngine.instantiate(backend, assetsPath);
    }
}
