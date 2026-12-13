package backend.song;

import java.util.List;

public class Beatmap {
    private final List<List<Note>> beatmap;

    public Beatmap(List<List<Note>> beatmap) {
        this.beatmap = beatmap;
    }

    public List<List<Note>> getBeatmap() {
        return beatmap;
    }
}
