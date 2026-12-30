
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class SimulationTest {

    @Test
    void simulationStartsAtTickZero() {
        Map map = new Map();
        Simulation simulation = new Simulation(map);

        assertEquals(0, simulation.getCurrentTick());
    }

    @Test
    void simulationStoresProvidedMap() {
        Map map = new Map();
        Simulation simulation = new Simulation(map);

        assertSame(map, simulation.getMap());
    }

    @Test
    void simulationRejectsNullMap() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new Simulation(null)
        );
    }

    @Test
    void tickIncreasesCurrentTickByOne() {
        Map map = new Map();
        Simulation simulation = new Simulation(map);

        simulation.tick();

        assertEquals(1, simulation.getCurrentTick());
    }

    @Test
    void multipleTicksIncreaseCurrentTickCorrectly() {
        Map map = new Map();
        Simulation simulation = new Simulation(map);

        simulation.tick();
        simulation.tick();
        simulation.tick();

        assertEquals(3, simulation.getCurrentTick());
    }

    @Test
    void runAdvancesSimulationBySpecifiedNumberOfTicks() {
        Map map = new Map();
        Simulation simulation = new Simulation(map);

        simulation.run(10);

        assertEquals(10, simulation.getCurrentTick());
    }

    @Test
    void runAddsTicksToExistingCount() {
        Map map = new Map();
        Simulation simulation = new Simulation(map);

        simulation.run(5);
        simulation.run(3);

        assertEquals(8, simulation.getCurrentTick());
    }

    @Test
    void runWithZeroTicksDoesNotAdvanceSimulation() {
        Map map = new Map();
        Simulation simulation = new Simulation(map);

        simulation.run(0);

        assertEquals(0, simulation.getCurrentTick());
    }

    @Test
    void runRejectsNegativeNumberOfTicks() {
        Map map = new Map();
        Simulation simulation = new Simulation(map);

        assertThrows(
            IllegalArgumentException.class,
            () -> simulation.run(-1)
        );

        assertEquals(0, simulation.getCurrentTick());
    }

    @Test
    void tickUpdatesMapIntersections() {
        Map map = new Map();
        Intersection intersection = new Intersection();
        map.addIntersection(intersection);

        TrafficLight northLight = intersection.getTrafficLight(0);
        int initialTicks = northLight.getTicksRemaining();

        Simulation simulation = new Simulation(map);
        simulation.tick();

        assertNotNull(northLight.getState());
        assertEquals(initialTicks - 1, northLight.getTicksRemaining());
    }
}
