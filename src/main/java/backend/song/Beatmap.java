package backend.song;

import java.util.List;

import backend.song.note.Note;

public record Beatmap(List<List<Note>> beatmap, double lifeDrainRate, double lifeGainPerScore, double fallSpeed) {

}
