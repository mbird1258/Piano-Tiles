package backend.song.note;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.lang.reflect.Field;
import java.util.List;
import java.util.stream.DoubleStream;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import backend.events.inputs.InputEvent;
import backend.events.inputs.InputManager;
import backend.events.score.Scorer;
import backend.events.score.Scorer1;

public class ShortNoteTest extends NoteTest {
    @Override
    @Test
    void checkTimeAfterHit() {
        Note note = new ShortNote(0, 2, 0.5);

        assertTrue(note.getCheckTime() >= note.getStartTime());
    }

    @Override
    @Test
    void finished() {
        Note note = new ShortNote(0, 2, 0.5);

        assertFalse(note.finished());
        note.increment();
        assertTrue(note.finished());
    }

    @Override
    @Test
    void unlinkedCopy() {
        Note note1 = new ShortNote(0, 2, 0.5);
        Note note2 = note1.copy();

        assertTrue(note1.getStartTime() == note2.getStartTime());
        assertTrue(note1.getEndTime() == note2.getEndTime());
        assertTrue(note1.getCheckTime() == note2.getCheckTime());

        try {
            Field startTime = Note.class.getDeclaredField("startTime");
            startTime.setAccessible(true);
            startTime.set(note1, 1);
        } catch (NoSuchFieldException e) {
            throw new RuntimeException("NoSuchFieldException (startTime)");
        } catch (NullPointerException e) {
            throw new RuntimeException("NullPointerException (startTime)");
        } catch (IllegalAccessException e) {
            throw new RuntimeException("IllegalAccessException (startTime)");
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("IllegalArgumentException (startTime)");
        }

        assertFalse(note1.getStartTime() == note2.getStartTime());
        assertTrue(note1.getEndTime() == note2.getEndTime());
    }

    private static Stream<Arguments> scoreGen() {
        double[] times = { -10, -5, -4, -3, -2, -1, -0.5, -0.2, 0, 0.2, 0.5, 1, 2, 3, 4, 5, 10 };
        return DoubleStream.of(times).mapToObj(time -> Arguments.of(new ShortNote(0, 2, 1), time));
    }

    @Override
    @ParameterizedTest
    @MethodSource("scoreGen")
    void score(Note note, double time) {
        Scorer scorer = new Scorer1(0.1, 100);
        InputManager inputManager = new InputManager(-1000, "A", 0);
        inputManager.update(List.of(
                new InputEvent(time, "A", InputEvent.State.DOWN)));

        try {
            Field judgeInterval = ShortNote.class.getDeclaredField("judgeInterval");
            judgeInterval.setAccessible(true);
            double judgeIntervalVal = judgeInterval.getDouble(note);
            assertEquals(scorer.score(note.getStartTime(), time, judgeIntervalVal, 1),
                    note.judgeScore(inputManager, scorer));
        } catch (NoSuchFieldException e) {
            throw new RuntimeException("NoSuchFieldException (startTime)");
        } catch (IllegalAccessException e) {
            throw new RuntimeException("IllegalAccessException (startTime)");
        }

    }
}
