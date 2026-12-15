package backend.utils;

import java.nio.file.Path;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class AudioPlayer {
    private final Clip clip;

    public AudioPlayer(Path file) {
        try {
            AudioInputStream stream = AudioSystem.getAudioInputStream(file.toFile());
            clip = AudioSystem.getClip();
            clip.open(stream);
        } catch (Exception e) {
            throw new RuntimeException("Audio loading failed");
        }
    }

    public void play() {
        clip.start();
    }

    public void pause() {
        clip.stop();
    }

    public double elapsedTime() {
        return clip.getMicrosecondPosition() * 1e-6;
    }
}
