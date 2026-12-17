package backend.events.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.stream.DoubleStream;
import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class ScorerTest {
    private static final double ERROR_ALLOWANCE = 1e-6;
    private static final double PERFECT_TIME = 1;
    private static final double PERFECT_SCORE = 100;
    private static final double INTERVAL = 5;

    private static Stream<Scorer> scorers() {
        return Stream.of(
                new Scorer1(PERFECT_TIME, PERFECT_SCORE));
    }

    private static Stream<Arguments> exactHitGen() {
        double[] times = { -1, -0.8, -0.6, -0.4, -0.2, 0, 0.2, 0.4, 0.6, 0.8, 1 };
        return scorers().flatMap(scorer -> DoubleStream.of(times).mapToObj(time -> Arguments.of(scorer, time)));
    }

    @ParameterizedTest
    @MethodSource("exactHitGen")
    void exactHit(Scorer scorer, double time) {
        assertEquals(PERFECT_SCORE, scorer.score(time, 0, INTERVAL, 1), ERROR_ALLOWANCE);
    }

    private static Stream<Arguments> poorHitGen() {
        double[] times = { -4.9, -4, -3, -2, -1.1, 1.1, 2, 3, 4, 4.9 };
        return scorers().flatMap(scorer -> DoubleStream.of(times).mapToObj(time -> Arguments.of(scorer, time)));
    }

    @ParameterizedTest
    @MethodSource("poorHitGen")
    void poorHit(Scorer scorer, double time) {
        double score = scorer.score(time, 0, INTERVAL, 1);
        assertTrue(score < PERFECT_SCORE);
        assertTrue(score > 0);
    }

    private static Stream<Arguments> missHitGen() {
        double[] times = { -9, -7, -5, 5, 7, 9 };
        return scorers().flatMap(scorer -> DoubleStream.of(times).mapToObj(time -> Arguments.of(scorer, time)));
    }

    @ParameterizedTest
    @MethodSource("missHitGen")
    void missHit(Scorer scorer, double time) {
        assertEquals(0, scorer.score(time, 0, INTERVAL, 1), ERROR_ALLOWANCE);
    }

    @ParameterizedTest
    @MethodSource("scorers")
    void modifierTest(Scorer scorer) {
        double baseVal = scorer.score(0, 0, INTERVAL, 1);
        assertEquals(baseVal * 0.5, scorer.score(0, 0, INTERVAL, 0.5));
        assertEquals(baseVal * 2, scorer.score(0, 0, INTERVAL, 2));
        assertEquals(baseVal * 5, scorer.score(0, 0, INTERVAL, 5));
    }
}

// @Test
// void scoreScalesLinearlyWithModifier() {
// double full = scorer.score(0, 0.05, INTERVAL, 1);

// assertEquals(full * 0.5, scorer.score(0, 0.05, INTERVAL, 0.5), EPS);
// assertEquals(full * 0.03, scorer.score(0, 0.05, INTERVAL, 0.03), EPS);
// }

// @Test
// void zeroModifierGivesZero() {
// assertEquals(0, scorer.score(0, 0, INTERVAL, 0), EPS);
// }

// @Test
// void perfectTimeAtLeastIntervalAlwaysGivesFullScore() {
// Scorer1 lenient = new Scorer1(0.2, PERFECT_SCORE);

// assertEquals(100, lenient.score(0, 0.15, INTERVAL, 1), EPS);
// assertEquals(100, lenient.score(0, 5.0, INTERVAL, 1), EPS);
// }

// @Test
// void scoreNeverIncreasesAsOffsetGrows() {
// double previous = Double.POSITIVE_INFINITY;

// for (double offset = 0; offset <= INTERVAL; offset += 0.005) {
// double score = scorer.score(0, offset, INTERVAL, 1);
// assertTrue(score <= previous + EPS, "score rose at offset " + offset);
// previous = score;
// }
// }

// @Test
// void scoreNeverNegativeBeyondInterval() {
// // Fails until Scorer1 clamps: currently (0.18 / 0.08)^(2/3) > 1, so score <
// 0
// assertTrue(scorer.score(0, 0.2, INTERVAL, 1) >= 0);
// }
// }