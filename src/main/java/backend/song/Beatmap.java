package backend.song;

import java.util.List;

import backend.song.note.Note;

public record Beatmap(List<List<Note>> beatmap, double lifeDrainRate, double lifeGainPerScore, double fallSpeed) {
    public Beatmap(Beatmap beatmap) {
        this(beatmap.beatmap(), beatmap.lifeDrainRate(), beatmap.lifeGainPerScore(), beatmap.fallSpeed());
    }
}
