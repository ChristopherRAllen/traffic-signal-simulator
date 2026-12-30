
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MapTest {

    @Test
    void newMapStartsWithNoIntersectionsOrRoads() {
        Map map = new Map();

        assertEquals(0, map.getIntersections().size());
        assertEquals(0, map.getRoads().size());
    }

    @Test
    void addIntersectionStoresIntersection() {
        Map map = new Map();
        Intersection intersection = new Intersection();

        map.addIntersection(intersection);

        assertEquals(1, map.getIntersections().size());
        assertEquals(intersection, map.getIntersection(0));
    }

    @Test
    void addIntersectionDoesNotAddDuplicate() {
        Map map = new Map();
        Intersection intersection = new Intersection();

        map.addIntersection(intersection);
        map.addIntersection(intersection);

        assertEquals(1, map.getIntersections().size());
    }

    @Test
    void addIntersectionRejectsNull() {
        Map map = new Map();

        assertThrows(
            IllegalArgumentException.class,
            () -> map.addIntersection(null)
        );
    }

    @Test
    void addRoadStoresRoadBetweenMapIntersections() {
        Map map = new Map();
        Intersection start = new Intersection();
        Intersection end = new Intersection();
        Road road = new Road(10);

        start.setEast(road);
        end.setWest(road);
        road.setStart(start);
        road.setEnd(end);

        map.addIntersection(start);
        map.addIntersection(end);
        map.addRoad(road);

        assertEquals(1, map.getRoads().size());
        assertEquals(road, map.getRoad(0));
    }

    @Test
    void addRoadRejectsNull() {
        Map map = new Map();

        assertThrows(
            IllegalArgumentException.class,
            () -> map.addRoad(null)
        );
    }

    @Test
    void addRoadRejectsMissingEndpoint() {
        Map map = new Map();
        Intersection start = new Intersection();
        Road road = new Road(10);

        road.setStart(start);
        map.addIntersection(start);

        assertThrows(
            IllegalArgumentException.class,
            () -> map.addRoad(road)
        );
    }

    @Test
    void addRoadRejectsIntersectionsNotOnMap() {
        Map map = new Map();
        Intersection start = new Intersection();
        Intersection end = new Intersection();
        Road road = new Road(10);

        road.setStart(start);
        road.setEnd(end);

        assertThrows(
            IllegalArgumentException.class,
            () -> map.addRoad(road)
        );
    }

    @Test
    void addRoadDoesNotAddDuplicate() {
        Map map = new Map();
        Intersection start = new Intersection();
        Intersection end = new Intersection();
        Road road = new Road(10);

        road.setStart(start);
        road.setEnd(end);

        map.addIntersection(start);
        map.addIntersection(end);
        map.addRoad(road);
        map.addRoad(road);

        assertEquals(1, map.getRoads().size());
    }

    @Test
    void getIntersectionRejectsInvalidIndex() {
        Map map = new Map();

        assertThrows(
            IllegalArgumentException.class,
            () -> map.getIntersection(0)
        );
    }

    @Test
    void getRoadRejectsInvalidIndex() {
        Map map = new Map();

        assertThrows(
            IllegalArgumentException.class,
            () -> map.getRoad(0)
        );
    }

    
    @Test
    void gettersReturnCopiesOfLists() {
        Map map = new Map();

        Intersection start = new Intersection();
        Intersection end = new Intersection();
        Road road = new Road(10);

        road.setStart(start);
        road.setEnd(end);

        map.addIntersection(start);
        map.addIntersection(end);
        map.addRoad(road);

        List<Intersection> intersections = map.getIntersections();
        List<Road> roads = map.getRoads();

        assertNotSame(intersections, map.getIntersections());
        assertNotSame(roads, map.getRoads());

        intersections.clear();
        roads.clear();

        assertEquals(2, map.getIntersections().size());
        assertEquals(1, map.getRoads().size());
    }


    @Test
    void updateAdvancesIntersections() {
        Map map = new Map();
        Intersection intersection = new Intersection();

        map.addIntersection(intersection);

        // The default north/south lights start green.
        TrafficLight northLight = intersection.getTrafficLight(0);
        int initialTicks = northLight.getTicksRemaining();

        map.update();

        assertNotNull(northLight.getState());
        assertEquals(initialTicks - 1, northLight.getTicksRemaining());
    }

    @Test
    private Road createConnectedRoad(Map map) {
        Intersection start = map.getIntersection(0);
        Intersection end = new Intersection();
        Road road = new Road(10);

        road.setStart(start);
        road.setEnd(end);

        map.addIntersection(end);
        map.addRoad(road);

        return road;
    }
}
