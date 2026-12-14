package backend.utils;

public class Clock {
    private final AudioPlayer audioPlayer;

    public Clock(AudioPlayer audioPlayer) {
        this.audioPlayer = audioPlayer;
    }

    public double getTime() {
        return audioPlayer.elapsedTime();
    }
}
