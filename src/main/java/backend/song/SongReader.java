package backend.song;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import backend.song.note.Note;

public class SongReader {
    private final Path file;

    public SongReader(Path file) {
        this.file = file;
    }

    public List<List<Note>> readFile() {
        try {
            List<String> lines = Files.readAllLines(file);

            int lanes = Integer.parseInt(lines.get(0));
            ArrayList<ArrayList<Note>> beatmap = new ArrayList<ArrayList<Note>>();
            for (int i = 0; i < lanes; i++) {
                beatmap.add(new ArrayList<Note>());
            }

            for (String line : lines.subList(1, lines.size())) {
                String[] cells = line.split(",");

                int lane = Integer.parseInt(cells[0]);
                double startTime = Double.parseDouble(cells[1]);
                double endTime = Double.parseDouble(cells[2]);
                int hits = Integer.parseInt(cells[3]);

                beatmap.get(lane).add(new Note(startTime, endTime, hits));
            }

            return beatmap.stream()
                    .map(sublist -> List.copyOf(sublist))
                    .toList();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
