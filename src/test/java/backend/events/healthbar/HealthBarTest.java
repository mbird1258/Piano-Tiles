package backend.events.healthbar;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.function.Supplier;
import java.util.stream.DoubleStream;
import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class HealthBarTest {
    private static final double ERROR_ALLOWANCE = 1e-6;
    private static final double DRAIN_RATE = 0.1;
    private static final double GAIN_PER_SCORE = 0.1;

    private static Stream<Supplier<HealthBar>> healthBars() {
        return Stream.of(
                () -> new cuspHealthBar(DRAIN_RATE, GAIN_PER_SCORE));
    }

    @ParameterizedTest
    @MethodSource("healthBars")
    void initialHealth(Supplier<HealthBar> healthBarFactory) {
        assertEquals(1, healthBarFactory.get().getHealth(), ERROR_ALLOWANCE);
    }

    @ParameterizedTest
    @MethodSource("healthBars")
    void clamping(Supplier<HealthBar> healthBarFactory) {
        HealthBar healthBar;

        healthBar = healthBarFactory.get();
        healthBar.update(0, 1000);
        assertEquals(1, healthBar.getHealth(), ERROR_ALLOWANCE);

        healthBar = healthBarFactory.get();
        healthBar.update(1000, 0);
        assertEquals(0, healthBar.getHealth(), ERROR_ALLOWANCE);
    }

    private static Stream<Arguments> drainGen() {
        double[] times = { 1, 2, 3, 4, 5, 10, 15, 20 };
        return healthBars()
                .flatMap(healthBar -> DoubleStream.of(times).mapToObj(time -> Arguments.of(healthBar, time)));
    }

    @ParameterizedTest
    @MethodSource("drainGen")
    void drain(Supplier<HealthBar> healthBarFactory, double time) {
        HealthBar healthBar = healthBarFactory.get();

        healthBar.update(time, 0);
        assertEquals(Math.clamp(1 - DRAIN_RATE * time, 0, 1), healthBar.getHealth(), ERROR_ALLOWANCE);
    }

    private static Stream<Arguments> gainGen() {
        double[] initialHealths = { 0.6, 0.4, 0.2, 0 };
        double[] scores = { 1, 2, 3, 4, 5, 10, 15, 20 };
        return healthBars()
                .flatMap(healthBar -> DoubleStream.of(initialHealths)
                        .boxed()
                        .flatMap(initialHealth -> DoubleStream.of(scores)
                                .mapToObj(score -> Arguments.of(healthBar, score, initialHealth))));
    }

    @ParameterizedTest
    @MethodSource("gainGen")
    void gain(Supplier<HealthBar> healthBarFactory, double score, double initialHealth) {
        HealthBar healthBar = healthBarFactory.get();
        double time = (1 - initialHealth) / DRAIN_RATE;

        healthBar.update(time, score);
        assertEquals(Math.clamp(initialHealth + GAIN_PER_SCORE * score, 0, 1), healthBar.getHealth(), ERROR_ALLOWANCE);
    }

    @ParameterizedTest
    @MethodSource("gainGen")
    void death(Supplier<HealthBar> healthBarFactory, double score, double initialHealth) {
        HealthBar healthBar = healthBarFactory.get();
        double time = (1 - initialHealth) / DRAIN_RATE;
        double expScore = Math.clamp(initialHealth + GAIN_PER_SCORE * score, 0, 1);

        healthBar.update(time, score);
        assertEquals(expScore == 0, healthBar.dead());
    }

    @ParameterizedTest
    @MethodSource("gainGen")
    void incrementalScoreAndTime(Supplier<HealthBar> healthBarFactory, double score, double initialHealth) {
        HealthBar healthBar;
        double time;
        double health;

        healthBar = healthBarFactory.get();
        time = (1 - initialHealth) / DRAIN_RATE;

        healthBar.update(time, score);
        health = healthBar.getHealth();

        healthBar.update(time, score);
        assertEquals(health, healthBar.getHealth(), ERROR_ALLOWANCE);

        healthBar = healthBarFactory.get();
        time = (1 - initialHealth) / DRAIN_RATE;

        healthBar.update(time, score);
        health = healthBar.getHealth();

        healthBar.update(2 * time, 2 * score);
        assertEquals(Math.clamp(2 * health - 1, 0, 1), healthBar.getHealth(), ERROR_ALLOWANCE);
    }
}
