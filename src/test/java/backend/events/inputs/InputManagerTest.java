package backend.events.inputs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

public class InputManagerTest {
    private static final double ERROR_ALLOWANCE = 1e-6;
    private static final double INPUT_COST = 1;

    @Test
    void initialState() {
        InputManager inputManager = new InputManager(0, "A", INPUT_COST);

        assertEquals(0, inputManager.getLast().time(), ERROR_ALLOWANCE);
        assertEquals(0, inputManager.getLastUp().time(), ERROR_ALLOWANCE);
        assertEquals(null, inputManager.getLastDown());
        assertEquals(0, inputManager.getInputCost());
    }

    @Test
    void ignoreWrongKeys() {
        InputManager inputManager1 = new InputManager(0, "A", INPUT_COST);
        inputManager1.update(List.of(
                new InputEvent(1, "A", InputEvent.State.DOWN)));

        InputManager inputManager2 = new InputManager(0, "A", INPUT_COST);
        inputManager2.update(List.of(
                new InputEvent(1, "A", InputEvent.State.DOWN),
                new InputEvent(2, "B", InputEvent.State.DOWN),
                new InputEvent(3, ";", InputEvent.State.DOWN),
                new InputEvent(3, "3", InputEvent.State.DOWN),
                new InputEvent(4, "b", InputEvent.State.DOWN)));

        assertEquals(inputManager1.getLast(), inputManager2.getLast());
        assertEquals(inputManager1.getLastUp(), inputManager2.getLastUp());
        assertEquals(inputManager1.getLastDown(), inputManager2.getLastDown());
        assertEquals(inputManager1.getInputCost(), inputManager2.getInputCost());
    }

    @Test
    void updatingLastUp() {
        InputManager inputManager1 = new InputManager(0, "A", INPUT_COST);
        inputManager1.update(List.of(
                new InputEvent(1, "A", InputEvent.State.DOWN)));

        InputManager inputManager2 = new InputManager(0, "A", INPUT_COST);
        inputManager2.update(List.of(
                new InputEvent(1, "A", InputEvent.State.DOWN),
                new InputEvent(2, "A", InputEvent.State.UP)));

        assertNotEquals(inputManager1.getLast(), inputManager2.getLast());
        assertNotEquals(inputManager1.getLastUp(), inputManager2.getLastUp());
        assertEquals(inputManager1.getLastDown(), inputManager2.getLastDown());
    }

    @Test
    void updatingLastDown() {
        InputManager inputManager1 = new InputManager(0, "A", INPUT_COST);
        inputManager1.update(List.of(
                new InputEvent(1, "A", InputEvent.State.UP)));

        InputManager inputManager2 = new InputManager(0, "A", INPUT_COST);
        inputManager2.update(List.of(
                new InputEvent(1, "A", InputEvent.State.UP),
                new InputEvent(2, "A", InputEvent.State.DOWN)));

        assertNotEquals(inputManager1.getLast(), inputManager2.getLast());
        assertEquals(inputManager1.getLastUp(), inputManager2.getLastUp());
        assertNotEquals(inputManager1.getLastDown(), inputManager2.getLastDown());
    }

    @Test
    void repeatedUpsAndDowns() {
        InputManager inputManager1 = new InputManager(0, "A", INPUT_COST);
        inputManager1.update(List.of(
                new InputEvent(4, "A", InputEvent.State.UP),
                new InputEvent(5, "A", InputEvent.State.DOWN)));

        InputManager inputManager2 = new InputManager(0, "A", INPUT_COST);
        inputManager2.update(List.of(
                new InputEvent(1, "A", InputEvent.State.DOWN),
                new InputEvent(2, "A", InputEvent.State.UP),
                new InputEvent(3, "A", InputEvent.State.DOWN),
                new InputEvent(4, "A", InputEvent.State.UP),
                new InputEvent(5, "A", InputEvent.State.DOWN)));

        assertEquals(inputManager1.getLast(), inputManager2.getLast());
        assertEquals(inputManager1.getLastUp(), inputManager2.getLastUp());
        assertEquals(inputManager1.getLastDown(), inputManager2.getLastDown());
    }

    @Test
    void inputCost() {
        InputManager inputManager1 = new InputManager(0, "A", INPUT_COST);
        inputManager1.update(List.of(
                new InputEvent(1, "A", InputEvent.State.UP),
                new InputEvent(2, "A", InputEvent.State.DOWN)));

        InputManager inputManager2 = new InputManager(0, "A", INPUT_COST);
        inputManager2.update(List.of(
                new InputEvent(1, "A", InputEvent.State.UP),
                new InputEvent(2, "A", InputEvent.State.DOWN),
                new InputEvent(3, "A", InputEvent.State.UP),
                new InputEvent(4, "A", InputEvent.State.DOWN)));

        assertEquals(INPUT_COST, inputManager1.getInputCost(), ERROR_ALLOWANCE);
        assertEquals(2 * INPUT_COST, inputManager2.getInputCost(), ERROR_ALLOWANCE);
    }

    @Test
    void inputCostResets() {
        InputManager inputManager = new InputManager(0, "A", INPUT_COST);
        inputManager.update(List.of(
                new InputEvent(1, "A", InputEvent.State.UP),
                new InputEvent(2, "A", InputEvent.State.DOWN)));

        assertNotEquals(0, inputManager.getInputCost(), ERROR_ALLOWANCE);
        assertEquals(0, inputManager.getInputCost(), ERROR_ALLOWANCE);
    }

    @Test
    void maxTimeUpdate() {
        InputManager inputManager1 = new InputManager(0, "A", INPUT_COST);
        inputManager1.update(2.5, List.of(
                new InputEvent(1, "A", InputEvent.State.UP),
                new InputEvent(2, "A", InputEvent.State.DOWN)));

        InputManager inputManager2 = new InputManager(0, "A", INPUT_COST);
        inputManager2.update(2.5, List.of(
                new InputEvent(1, "A", InputEvent.State.UP),
                new InputEvent(2, "A", InputEvent.State.DOWN),
                new InputEvent(3, "A", InputEvent.State.UP),
                new InputEvent(4, "A", InputEvent.State.DOWN)));

        assertEquals(inputManager1.getLast(), inputManager2.getLast());
        assertEquals(inputManager1.getLastUp(), inputManager2.getLastUp());
        assertEquals(inputManager1.getLastDown(), inputManager2.getLastDown());
        assertEquals(inputManager1.getInputCost(), inputManager2.getInputCost());
    }
}
