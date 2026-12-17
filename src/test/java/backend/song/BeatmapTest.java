package backend.song;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

import backend.song.note.LongNote;
import backend.song.note.Note;
import backend.song.note.ShortNote;

public class BeatmapTest {
        private static boolean noteEquals(Note note1, Note note2) {
                return note1.getStartTime() == note2.getStartTime() &&
                                note1.getEndTime() == note2.getEndTime() &&
                                note1.getCheckTime() == note2.getCheckTime();
        }

        @Test
        void sameData() {
                Beatmap beatmap1 = new Beatmap(List.of(
                                List.of(new LongNote(0, 1, 0.5, 3),
                                                new ShortNote(1, 2, 0.5),
                                                new ShortNote(2, 3, 0.5)),
                                List.of(new ShortNote(1, 5, 0.5))),
                                1, 2, 3, 4);

                Beatmap beatmap2 = new Beatmap(beatmap1);

                assertEquals(
                                beatmap1.lifeDrainRate(),
                                beatmap2.lifeDrainRate());
                assertEquals(
                                beatmap1.lifeGainPerScore(),
                                beatmap2.lifeGainPerScore());
                assertEquals(
                                beatmap1.fallSpeed(),
                                beatmap2.fallSpeed());
                assertEquals(
                                beatmap1.inputCost(),
                                beatmap2.inputCost());
                assertTrue(noteEquals(
                                beatmap1.beatmap().get(0).get(0),
                                beatmap2.beatmap().get(0).get(0)));
                assertTrue(noteEquals(
                                beatmap1.beatmap().get(0).get(1),
                                beatmap2.beatmap().get(0).get(1)));
                assertTrue(noteEquals(
                                beatmap1.beatmap().get(0).get(2),
                                beatmap2.beatmap().get(0).get(2)));
                assertTrue(noteEquals(
                                beatmap1.beatmap().get(1).get(0),
                                beatmap2.beatmap().get(1).get(0)));
        }

        @Test
        void unlinkedNoteInfo() {
                Beatmap beatmap1 = new Beatmap(List.of(
                                List.of(new LongNote(0, 1, 0.1, 3),
                                                new ShortNote(1, 2, 0.1),
                                                new ShortNote(2, 3, 0.1)),
                                List.of(new ShortNote(1, 5, 0.1))),
                                1, 2, 3, 4);

                Beatmap beatmap2 = new Beatmap(beatmap1);

                beatmap1.beatmap().get(0).get(0).increment();

                assertNotEquals(
                                beatmap1.beatmap().get(0).get(0).getCheckTime(),
                                beatmap2.beatmap().get(0).get(0).getCheckTime());
        }

        @Test
        void immutableOutput() {
                Beatmap beatmap1 = new Beatmap(List.of(
                                List.of(new LongNote(0, 1, 0.5, 3),
                                                new ShortNote(1, 2, 0.5),
                                                new ShortNote(2, 3, 0.5)),
                                List.of(new ShortNote(1, 5, 0.5))),
                                1, 2, 3, 4);

                Beatmap beatmap2 = new Beatmap(beatmap1);

                assertThrows(UnsupportedOperationException.class, () -> beatmap2.beatmap().get(0).remove(0));
        }
}
