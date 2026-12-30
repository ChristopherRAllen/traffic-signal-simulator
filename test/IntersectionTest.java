
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class IntersectionTest {

    @Test
    void intersectionStartsWithCorrectDefaultStates() {
        Intersection intersection = new Intersection();

        assertEquals(TrafficLight.TrafficLightState.GREEN,
                intersection.getTrafficLight(0).getState());
        assertEquals(TrafficLight.TrafficLightState.RED,
                intersection.getTrafficLight(1).getState());
        assertEquals(TrafficLight.TrafficLightState.GREEN,
                intersection.getTrafficLight(2).getState());
        assertEquals(TrafficLight.TrafficLightState.RED,
                intersection.getTrafficLight(3).getState());
    }

    @Test
    void intersectionHasFourTrafficLights() {
        Intersection intersection = new Intersection();

        assertEquals(4, intersection.getTrafficLights().size());
    }

    @Test
    void intersectionHasDefaultMaximumDuration() {
        Intersection intersection = new Intersection();

        assertEquals(100, intersection.getMaxDuration());
    }

    @Test
    void setMaxDurationAcceptsPositiveValues() {
        Intersection intersection = new Intersection();

        intersection.setMaxDuration(50);

        assertEquals(50, intersection.getMaxDuration());
    }

    @Test
    void setMaxDurationRejectsZeroAndNegativeValues() {
        Intersection intersection = new Intersection();

        assertThrows(IllegalArgumentException.class,
                () -> intersection.setMaxDuration(0));
        assertThrows(IllegalArgumentException.class,
                () -> intersection.setMaxDuration(-1));
    }

    @Test
    void getTrafficLightRejectsInvalidIndexes() {
        Intersection intersection = new Intersection();

        assertThrows(IllegalArgumentException.class,
                () -> intersection.getTrafficLight(-1));
        assertThrows(IllegalArgumentException.class,
                () -> intersection.getTrafficLight(4));
    }

    @Test
    void setTrafficLightsRejectsIncorrectNumberOfLights() {
        Intersection intersection = new Intersection();

        assertThrows(IllegalArgumentException.class,
                () -> intersection.setTrafficLights(new ArrayList<>()));

        List<TrafficLight> threeLights = List.of(
                new TrafficLight(),
                new TrafficLight(),
                new TrafficLight()
        );

        assertThrows(IllegalArgumentException.class,
                () -> intersection.setTrafficLights(threeLights));
    }

    @Test
    void setTrafficLightsRejectsNullListAndNullLights() {
        Intersection intersection = new Intersection();

        assertThrows(IllegalArgumentException.class,
                () -> intersection.setTrafficLights(null));

        List<TrafficLight> lights = new ArrayList<>();
        lights.add(new TrafficLight());
        lights.add(new TrafficLight());
        lights.add(null);
        lights.add(new TrafficLight());

        assertThrows(IllegalArgumentException.class,
                () -> intersection.setTrafficLights(lights));
    }

    @Test
    void setTrafficLightsRejectsConflictingGreenDirections() {
        Intersection intersection = new Intersection();

        List<TrafficLight> lights = new ArrayList<>();

        TrafficLight north = new TrafficLight();
        north.setState(TrafficLight.TrafficLightState.GREEN);

        TrafficLight east = new TrafficLight();
        east.setState(TrafficLight.TrafficLightState.GREEN);

        TrafficLight south = new TrafficLight();
        south.setState(TrafficLight.TrafficLightState.RED);

        TrafficLight west = new TrafficLight();
        west.setState(TrafficLight.TrafficLightState.RED);

        lights.add(north);
        lights.add(east);
        lights.add(south);
        lights.add(west);

        assertThrows(IllegalArgumentException.class,
                () -> intersection.setTrafficLights(lights));
    }

    @Test
    void setTrafficLightsRejectsDurationsAboveMaximum() {
        Intersection intersection = new Intersection();
        intersection.setMaxDuration(40);

        List<TrafficLight> lights = new ArrayList<>();

        TrafficLight north = new TrafficLight();
        north.setGreenDuration(41);

        TrafficLight east = new TrafficLight();
        TrafficLight south = new TrafficLight();
        TrafficLight west = new TrafficLight();

        lights.add(north);
        lights.add(east);
        lights.add(south);
        lights.add(west);

        assertThrows(IllegalArgumentException.class,
                () -> intersection.setTrafficLights(lights));
    }

    @Test
    void updateNeverAllowsConflictingGreenDirections() {
        Intersection intersection = new Intersection();

        for (int i = 0; i < 200; i++) {
            intersection.update();

            boolean northSouthGreen =
                    intersection.getTrafficLight(0).getState()
                            == TrafficLight.TrafficLightState.GREEN
                    || intersection.getTrafficLight(2).getState()
                            == TrafficLight.TrafficLightState.GREEN;

            boolean eastWestGreen =
                    intersection.getTrafficLight(1).getState()
                            == TrafficLight.TrafficLightState.GREEN
                    || intersection.getTrafficLight(3).getState()
                            == TrafficLight.TrafficLightState.GREEN;

            assertTrue(!(northSouthGreen && eastWestGreen),
                    "North-South and East-West must not be green together.");
        }
    }

    @Test
    void canConnectRoadsToAllFourDirections() {
        Intersection intersection = new Intersection();

        Road north = new Road(10);
        Road east = new Road(10);
        Road south = new Road(10);
        Road west = new Road(10);

        intersection.setNorth(north);
        intersection.setEast(east);
        intersection.setSouth(south);
        intersection.setWest(west);

        assertEquals(north, intersection.getNorth());
        assertEquals(east, intersection.getEast());
        assertEquals(south, intersection.getSouth());
        assertEquals(west, intersection.getWest());
    }
    /*
    @Test
    void updateAddsTrafficToOnlyAvailableRoad() {
        Intersection intersection = new Intersection();

        Road north = new Road(1);
        Road east = new Road(1);
        Road south = new Road(1);
        Road west = new Road(1);

        intersection.setNorth(north);
        intersection.setEast(east);
        intersection.setSouth(south);
        intersection.setWest(west);

        east.setTrafficCount(east.getMaxTraffic());
        south.setTrafficCount(south.getMaxTraffic());
        west.setTrafficCount(west.getMaxTraffic());

        intersection.update();

        assertEquals(1, north.getTrafficCount());
        assertEquals(2, east.getTrafficCount());
        assertEquals(2, south.getTrafficCount());
        assertEquals(2, west.getTrafficCount());
    }
        */
    @Test
    void updateDoesNotAddTrafficToRoadWithRedLight() {
        Intersection intersection = new Intersection();
        Road eastRoad = new Road(10);

        intersection.setEast(eastRoad);

        // East's default traffic light is red.
        intersection.update();

        assertEquals(0, eastRoad.getTrafficCount());
    }

    @Test
    void updateDoesNothingWhenAllRoadsAreFull() {
        Intersection intersection = new Intersection();

        Road north = new Road(1);
        Road east = new Road(1);
        Road south = new Road(1);
        Road west = new Road(1);

        north.setTrafficCount(north.getMaxTraffic());
        east.setTrafficCount(east.getMaxTraffic());
        south.setTrafficCount(south.getMaxTraffic());
        west.setTrafficCount(west.getMaxTraffic());

        intersection.setNorth(north);
        intersection.setEast(east);
        intersection.setSouth(south);
        intersection.setWest(west);

        intersection.update();

        assertEquals(2, north.getTrafficCount());
        assertEquals(2, east.getTrafficCount());
        assertEquals(2, south.getTrafficCount());
        assertEquals(2, west.getTrafficCount());
    }

    @Test
    void updateHandlesNoConnectedRoads() {
        Intersection intersection = new Intersection();

        intersection.update();

        assertEquals(4, intersection.getTrafficLights().size());
    }

    
    @Test
    void carMovesFromEntryRoadToConnectingRoadWhenLightIsGreen() {
        Intersection intersection = new Intersection();
        Intersection nextIntersection = new Intersection();

        // Create an entry road carrying one car.
        EntryRoad entryRoad = new EntryRoad(10, 0);
        entryRoad.setEnd(intersection);
        entryRoad.setTrafficCount(1);

        // Create the road connecting the intersections.
        Road connectingRoad = new Road(10);
        connectingRoad.setStart(intersection);
        connectingRoad.setEnd(nextIntersection);

        // Connect the roads to the intersection.
        intersection.setNorth(entryRoad);
        intersection.setEast(connectingRoad);

        // North's default light is green.
        intersection.update();

        assertEquals(0, entryRoad.getTrafficCount());
        assertEquals(1, connectingRoad.getTrafficCount());
    }

    
    @Test
    void carExitsSimulationWhenExitDirectionIsGreen() {
        Intersection intersection = new Intersection();
        Intersection previousIntersection = new Intersection();

        // Create a connecting road with one car arriving.
        Road connectingRoad = new Road(10);
        connectingRoad.setStart(previousIntersection);
        connectingRoad.setEnd(intersection);
        connectingRoad.setTrafficCount(1);

        // Create an exit road leading out of the simulation.
        ExitRoad exitRoad = new ExitRoad(10);
        exitRoad.setStart(intersection);

        // Connect the roads to the intersection.
        intersection.setWest(connectingRoad);
        intersection.setNorth(exitRoad);

        // North's default light is green.
        intersection.update();

        assertEquals(0, connectingRoad.getTrafficCount());
        assertEquals(0, exitRoad.getTrafficCount());
        assertEquals(1, intersection.getCarsExited());
    }

}
