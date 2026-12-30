
public class SimulationSetup {

    public static Map createMap() {
        Map map = new Map();

        // Create two intersections.
        Intersection first = new Intersection();
        Intersection second = new Intersection();

        map.addIntersection(first);
        map.addIntersection(second);

        // Connect the two intersections.
        Road connectingRoad = new Road(10);
        connectingRoad.setStart(first);
        connectingRoad.setEnd(second);
        map.addRoad(connectingRoad);

        first.setEast(connectingRoad);
        second.setWest(connectingRoad);

        // First intersection: north entry road.
        EntryRoad firstNorth = new EntryRoad(10, 3);
        firstNorth.setEnd(first);
        map.addRoad(firstNorth);
        first.setNorth(firstNorth);

        // First intersection: south entry road.
        EntryRoad firstSouth = new EntryRoad(10, 3);
        firstSouth.setEnd(first);
        map.addRoad(firstSouth);
        first.setSouth(firstSouth);

        // First intersection: west entry road.
        EntryRoad firstWest = new EntryRoad(10, 5);
        firstWest.setEnd(first);
        map.addRoad(firstWest);
        first.setWest(firstWest);

        // Second intersection: north exit road.
        ExitRoad secondNorth = new ExitRoad(10);
        secondNorth.setStart(second);
        map.addRoad(secondNorth);
        second.setNorth(secondNorth);

        // Second intersection: south exit road.
        ExitRoad secondSouth = new ExitRoad(10);
        secondSouth.setStart(second);
        map.addRoad(secondSouth);
        second.setSouth(secondSouth);

        // Second intersection: east exit road.
        ExitRoad secondEast = new ExitRoad(10);
        secondEast.setStart(second);
        map.addRoad(secondEast);
        second.setEast(secondEast);

        return map;
    }
}
