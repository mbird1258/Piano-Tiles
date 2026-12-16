package backend.song;

import java.util.List;

import backend.song.note.Note;

public record Beatmap(List<List<Note>> beatmap, double lifeDrainRate, double lifeGainPerScore, double fallSpeed,
        double inputCost) {
    public Beatmap(Beatmap beatmap) {
        List<List<Note>> beatmapCopy = beatmap.beatmap().stream()
                .map(laneNotes -> laneNotes.stream()
                        .map(Note::copy)
                        .toList())
                .toList();

        this(beatmapCopy, beatmap.lifeDrainRate(), beatmap.lifeGainPerScore(), beatmap.fallSpeed(),
                beatmap.inputCost());
    }
}
