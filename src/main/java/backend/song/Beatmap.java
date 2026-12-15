package backend.song;

import java.util.ArrayList;
import java.util.List;

import backend.song.note.Note;

public record Beatmap(List<List<Note>> beatmap, double lifeDrainRate, double lifeGainPerScore, double fallSpeed) {
    public Beatmap(Beatmap beatmap) {
        List<List<Note>> beatmapCopy = beatmap.beatmap().stream()
                .map(List::copyOf)
                .toList();

        this(beatmapCopy, beatmap.lifeDrainRate(), beatmap.lifeGainPerScore(), beatmap.fallSpeed());
    }
}
