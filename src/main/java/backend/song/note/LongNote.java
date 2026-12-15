package backend.song.note;

public final class LongNote extends Note {
    private final double judgeInterval;
    private final int hits;
    private int hitIndex;

    public LongNote(double startTime, double endTime, double judgeInterval, int hits) {
        super(startTime, endTime);

        this.judgeInterval = judgeInterval;
        this.hits = hits;
        this.hitIndex = 0;
    }

    public double getJudgeTime() {
        return startTime + hitIndex / hits * (endTime - startTime);
    }

    public double getJudgeInterval() {
        if (hitIndex == 0) {
            return judgeInterval;
        } else {
            return 0;
        }
    }

    public void increment() {
        hitIndex++;
    }

    public boolean finished() {
        return hitIndex == hits;
    }

    public double getScoreModifier() {
        if (hitIndex == 0) {
            return 1;
        } else {
            return 0.2;
        }
    }
}
