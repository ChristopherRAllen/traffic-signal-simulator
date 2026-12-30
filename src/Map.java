
import java.util.ArrayList;
import java.util.List;

public class Map {
    private final List<Intersection> intersections = new ArrayList<>();
    private final List<Road> roads = new ArrayList<>();

    public void addIntersection(Intersection intersection) {
        if (intersection == null) {
            throw new IllegalArgumentException(
                "Intersection cannot be null."
            );
        }

        if (!intersections.contains(intersection)) {
            intersections.add(intersection);
        }
    }

    
    public void addRoad(Road road) {
        if (road == null) {
            throw new IllegalArgumentException("Road cannot be null.");
        }

        if (roads.contains(road)) {
            return;
        }

        // Entry roads lead into an intersection.
        if (road instanceof EntryRoad) {
            Intersection end = road.getEnd();

            if (end == null || !intersections.contains(end)) {
                throw new IllegalArgumentException(
                    "Entry road must have an end intersection added to the map first."
                );
            }

            roads.add(road);
            return;
        }

        // Exit roads lead away from an intersection.
        if (road instanceof ExitRoad) {
            Intersection start = road.getStart();

            if (start == null || !intersections.contains(start)) {
                throw new IllegalArgumentException(
                    "Exit road must have a start intersection added to the map first."
                );
            }

            roads.add(road);
            return;
        }

        // Regular roads connect two intersections.
        Intersection start = road.getStart();
        Intersection end = road.getEnd();

        if (start == null || end == null) {
            throw new IllegalArgumentException(
                "Road must have a start and end intersection."
            );
        }

        if (!intersections.contains(start) || !intersections.contains(end)) {
            throw new IllegalArgumentException(
                "Both road intersections must be added to the map first."
            );
        }

        roads.add(road);
    }


    public List<Intersection> getIntersections() {
        return new ArrayList<>(intersections);
    }

    public List<Road> getRoads() {
        return new ArrayList<>(roads);
    }

    public Intersection getIntersection(int index) {
        if (index < 0 || index >= intersections.size()) {
            throw new IllegalArgumentException(
                "Invalid intersection index."
            );
        }

        return intersections.get(index);
    }

    public Road getRoad(int index) {
        if (index < 0 || index >= roads.size()) {
            throw new IllegalArgumentException(
                "Invalid road index."
            );
        }

        return roads.get(index);
    }

    public void update() {
        // Generate traffic on entry roads.
        for (Road road : roads) {
            if (road instanceof EntryRoad) {
                ((EntryRoad) road).updateArrivals();
            }
        }

        // Update traffic lights and intersections.
        for (Intersection intersection : intersections) {
            intersection.update();
        }
    }
}
