package frontend;

import backend.utils.Settings;

public class Layout {
    private final int lanes;
    private final double laneWidth;
    private final double lanePadding;
    private final double fallSpeed;

    public Layout(int lanes, double lanePadding, double fallSpeed) {
        this.lanes = lanes;
        this.laneWidth = (double) Settings.aspectX() / lanes;
        this.lanePadding = lanePadding;
        this.fallSpeed = fallSpeed;
    }

    public double laneXLeft(int lane, boolean padded) {
        if (padded) {
            return laneWidth * (lane + lanePadding);
        } else {
            return laneWidth * lane;
        }
    }

    public double laneXCenter(int lane) {
        return laneWidth * (lane + 0.5);
    }

    public double laneXRight(int lane, boolean padded) {
        if (padded) {
            return laneWidth * (lane + 1 - lanePadding);
        } else {
            return laneWidth * (lane + 1);
        }
    }

    public double initialY(double time) {
        return fallSpeed * time + Settings.scoreLineY();
    }

    public double yOffset(double gameTime) {
        return -fallSpeed * gameTime;
    }

    public boolean isVisible(double y1, double y2) {
        return y2 > 0 && y1 < Settings.aspectY();
    }

    public int getLanes() {
        return lanes;
    }
}
