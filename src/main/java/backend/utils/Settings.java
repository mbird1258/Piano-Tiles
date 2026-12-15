package backend.utils;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Settings {
    public static List<String> laneKeys;
    public static double lifeDrainModifier;
    public static double lifeGainModifier;
    public static double judgeIntervalModifier;
    public static double fallSpeedModifier;
    public static double musicVolume;
    public static double hitVolume;
    public static int windowWidth;
    public static int windowHeight;

    public static void readConfig(Path file) {
        try {
            List<String> lines = Files.readAllLines(file);

            laneKeys = List.of(lines.get(0).split(","));
            List<String> settings = List.of(lines.get(1).split(","));

            lifeDrainModifier = Double.parseDouble(settings.get(0));
            lifeGainModifier = Double.parseDouble(settings.get(1));
            judgeIntervalModifier = Double.parseDouble(settings.get(2));
            fallSpeedModifier = Double.parseDouble(settings.get(3));
            musicVolume = Double.parseDouble(settings.get(4));
            hitVolume = Double.parseDouble(settings.get(5));
            windowWidth = Integer.parseInt(settings.get(6));
            windowHeight = Integer.parseInt(settings.get(7));
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
