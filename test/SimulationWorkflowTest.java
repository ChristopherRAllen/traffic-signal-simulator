
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SimulationWorkflowTest {

    @Test
    void simulationRunsTrafficThroughTheNetwork() {
        // Create the map and simulation.
        Map map = SimulationSetup.createMap();
        Simulation simulation = new Simulation(map);

        // Verify the initial setup.
        assertEquals(2, map.getIntersections().size());
        assertEquals(7, map.getRoads().size());
        assertEquals(0, simulation.getCurrentTick());

        // Run the simulation for 20 ticks.
        simulation.run(20);

        // Verify that the simulation completed the requested ticks.
        assertEquals(20, simulation.getCurrentTick());

        // Verify that entry roads generated traffic.
        int totalCarsOnEntryRoads = 0;

        for (Road road : map.getRoads()) {
            if (road instanceof EntryRoad) {
                totalCarsOnEntryRoads += road.getTrafficCount();
            }
        }

        // Verify that cars have entered the network.
        int totalCarsExited = 0;

        for (Intersection intersection : map.getIntersections()) {
            totalCarsExited += intersection.getCarsExited();
        }

        assertTrue(
                totalCarsOnEntryRoads > 0 || totalCarsExited > 0,
                "Traffic should enter the network during the simulation."
        );

        assertTrue(
                totalCarsExited > 0,
                "At least one car should exit the network during the simulation."
        );
    }
}
