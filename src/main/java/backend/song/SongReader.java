package backend.song;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import backend.song.note.LongNote;
import backend.song.note.Note;
import backend.song.note.ShortNote;
import backend.utils.Settings;

public class SongReader {
    public static Beatmap readFile(Path file) {
        try {
            List<String> lines = Files.readAllLines(file);

            List<String> parameters = List.of(lines.get(0).split(","));

            int lanes = Integer.parseInt(parameters.get(0));
            double lifeDrainRate = Double.parseDouble(parameters.get(1));
            double lifeGainPerScore = Double.parseDouble(parameters.get(2));
            double fallSpeed = Double.parseDouble(parameters.get(3));
            double inputCost = Double.parseDouble(parameters.get(4));

            ArrayList<ArrayList<Note>> beatmap = new ArrayList<ArrayList<Note>>();
            for (int i = 0; i < lanes; i++) {
                beatmap.add(new ArrayList<Note>());
            }

            for (String line : lines.subList(1, lines.size())) {
                String[] cells = line.split(",");

                int type = Integer.parseInt(cells[0]);
                int lane = Integer.parseInt(cells[1]);
                double startTime = Double.parseDouble(cells[2]);
                double endTime = Double.parseDouble(cells[3]);
                double judgeInterval = Settings.judgeIntervalModifier() * Double.parseDouble(cells[4]);

                switch (type) {
                    case 0:
                        beatmap.get(lane).add(new ShortNote(startTime, endTime, judgeInterval));
                        break;

                    case 1:
                        int hits = Integer.parseInt(cells[5]);
                        beatmap.get(lane).add(new LongNote(startTime, endTime, judgeInterval, hits));
                        break;
                }
            }

            return new Beatmap(beatmap.stream().map(sublist -> List.copyOf(sublist)).toList(), lifeDrainRate,
                    lifeGainPerScore, fallSpeed, inputCost);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
