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
    public static double scoreX;
    public static double scoreY;
    public static boolean scoreCenterX;
    public static boolean scoreCenterY;
    public static double healthBarHeight;
    public static String healthBarFillHex;
    public static String healthBarBackHex;
    public static double lanePadding;
    public static double perfectTime;
    public static double perfectScore;
    public static double inputCostMult;
    public static double inputDelay;

    public static final int aspectX = 1920;
    public static final int aspectY = 1080;
    public static final double scoreLineY = 165.0 / 1080 * aspectY;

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
            scoreX = Double.parseDouble(settings.get(8));
            scoreY = Double.parseDouble(settings.get(9));
            scoreCenterX = Boolean.parseBoolean(settings.get(10));
            scoreCenterY = Boolean.parseBoolean(settings.get(11));
            healthBarHeight = Double.parseDouble(settings.get(12));
            healthBarFillHex = settings.get(13);
            healthBarBackHex = settings.get(14);
            lanePadding = Double.parseDouble(settings.get(15));
            perfectTime = Double.parseDouble(settings.get(16));
            perfectScore = Double.parseDouble(settings.get(17));
            inputCostMult = Double.parseDouble(settings.get(18));
            inputDelay = Double.parseDouble(settings.get(19));
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
