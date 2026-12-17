package backend.utils.clock;

import backend.utils.AudioPlayer;

public class AudioClock implements Clock {
    private final AudioPlayer audioPlayer;

    public AudioClock(AudioPlayer audioPlayer) {
        this.audioPlayer = audioPlayer;
    }

    public double getTime() {
        return audioPlayer.elapsedTime();
    }
}
