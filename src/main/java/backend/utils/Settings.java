package backend.utils;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Settings {
    private static List<String> laneKeys;
    private static double lifeDrainModifier;
    private static double lifeGainModifier;
    private static double judgeIntervalModifier;
    private static double fallSpeedModifier;
    private static double musicVolume;
    private static double hitVolume;
    private static int windowWidth;
    private static int windowHeight;
    private static double scoreX;
    private static double scoreY;
    private static boolean scoreCenterX;
    private static boolean scoreCenterY;
    private static double healthBarHeight;
    private static String healthBarFillHex;
    private static String healthBarBackHex;
    private static double lanePadding;
    private static double perfectTime;
    private static double perfectScore;
    private static double inputCostMult;
    private static double inputDelay;

    private static final int aspectX = 1920;
    private static final int aspectY = 1080;
    private static final double scoreLineY = 165.0 / 1080 * aspectY;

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

    public static List<String> laneKeys() {
        return laneKeys;
    }

    public static double lifeDrainModifier() {
        return lifeDrainModifier;
    }

    public static double lifeGainModifier() {
        return lifeGainModifier;
    }

    public static double judgeIntervalModifier() {
        return judgeIntervalModifier;
    }

    public static double fallSpeedModifier() {
        return fallSpeedModifier;
    }

    public static double musicVolume() {
        return musicVolume;
    }

    public static double hitVolume() {
        return hitVolume;
    }

    public static int windowWidth() {
        return windowWidth;
    }

    public static int windowHeight() {
        return windowHeight;
    }

    public static double scoreX() {
        return scoreX;
    }

    public static double scoreY() {
        return scoreY;
    }

    public static boolean scoreCenterX() {
        return scoreCenterX;
    }

    public static boolean scoreCenterY() {
        return scoreCenterY;
    }

    public static double healthBarHeight() {
        return healthBarHeight;
    }

    public static String healthBarFillHex() {
        return healthBarFillHex;
    }

    public static String healthBarBackHex() {
        return healthBarBackHex;
    }

    public static double lanePadding() {
        return lanePadding;
    }

    public static double perfectTime() {
        return perfectTime;
    }

    public static double perfectScore() {
        return perfectScore;
    }

    public static double inputCostMult() {
        return inputCostMult;
    }

    public static double inputDelay() {
        return inputDelay;
    }

    public static int aspectX() {
        return aspectX;
    }

    public static int aspectY() {
        return aspectY;
    }

    public static double scoreLineY() {
        return scoreLineY;
    }

}
