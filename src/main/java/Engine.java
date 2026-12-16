import java.nio.file.Path;

import backend.GameEngine;
import backend.events.HealthBar;
import backend.events.score.Scorer;
import backend.events.score.Scorer1;
import backend.song.Beatmap;
import backend.song.SongReader;
import backend.utils.AudioPlayer;
import backend.utils.Clock;
import backend.utils.Settings;
import frontend.FrontendEngine;

public class Engine {
    public static void main(String[] args) {
        // run with ./gradlew run --args="[song] 1"

        Settings.readConfig(Path.of("assets/settings.csv"));

        if (args.length != 2) {
            throw new RuntimeException("invalid arguments passed (expecting [name] [scorerInd])");
        }

        String name = args[0];
        int scorerInd = Integer.parseInt(args[1]);

        Scorer scorer = switch (scorerInd) {
            case 1 -> new Scorer1(Settings.perfectTime(), Settings.perfectScore());
            default -> throw new RuntimeException("invalid scorer argument");
        };

        Path beatmapPath = Path.of(String.format("assets/beatmaps/%s.csv", name));
        Path songPath = Path.of(String.format("assets/songs/%s.wav", name));
        String assetsPath = "assets/frontend/";

        Beatmap beatmap = SongReader.readFile(beatmapPath);
        AudioPlayer audioPlayer = new AudioPlayer(songPath);
        Clock clock = new Clock(audioPlayer);
        HealthBar healthBar = new HealthBar(beatmap.lifeDrainRate() * Settings.lifeDrainModifier(),
                beatmap.lifeGainPerScore() * Settings.lifeGainModifier());

        GameEngine backend = new GameEngine(beatmap, scorer, audioPlayer, clock, healthBar);

        FrontendEngine.instantiate(backend, assetsPath);
    }
}
