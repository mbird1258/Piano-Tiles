package backend.song.note;

import org.junit.jupiter.api.Test;

public abstract class NoteTest {
    protected static final double ERROR_ALLOWANCE = 1e-6;

    @Test
    abstract void checkTimeAfterHit();

    @Test
    abstract void finished();

    @Test
    abstract void unlinkedCopy();

    @Test
    abstract void score(Note note, double time);
}
