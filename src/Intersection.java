
import java.util.ArrayList;
import java.util.List;

public class Intersection {
    private List<TrafficLight> trafficLights = new ArrayList<>();
    private int maxDuration = 100;

    private Road North;
    private Road East;
    private Road South;
    private Road West;

    private int carsExited = 0;

    public Intersection() {
        defaultTrafficLights();
    }

    private void defaultTrafficLights() {
        trafficLights.clear();

        for (int i = 0; i < 4; i++) {
            trafficLights.add(new TrafficLight());
        }

        trafficLights.get(0).setState(
                TrafficLight.TrafficLightState.GREEN);
        trafficLights.get(2).setState(
                TrafficLight.TrafficLightState.GREEN);
    }

    public Road getNorth() {
        return North;
    }

    public void setNorth(Road north) {
        North = north;
    }

    public Road getEast() {
        return East;
    }

    public void setEast(Road east) {
        East = east;
    }

    public Road getSouth() {
        return South;
    }

    public void setSouth(Road south) {
        South = south;
    }

    public Road getWest() {
        return West;
    }

    public void setWest(Road west) {
        West = west;
    }

    public void setMaxDuration(int duration) {
        if (duration <= 0) {
            throw new IllegalArgumentException(
                    "Duration must be a positive integer.");
        }

        maxDuration = duration;
    }

    public int getMaxDuration() {
        return maxDuration;
    }

    public List<TrafficLight> getTrafficLights() {
        return new ArrayList<>(trafficLights);
    }

    public TrafficLight getTrafficLight(int index) {
        if (index < 0 || index >= trafficLights.size()) {
            throw new IllegalArgumentException(
                    "Invalid traffic light index. Must be between 0 and 3.");
        }

        return trafficLights.get(index);
    }

    public int getCarsExited() {
        return carsExited;
    }

    private boolean checkTrafficLightStates(List<TrafficLight> lights) {
        TrafficLight.TrafficLightState green =
                TrafficLight.TrafficLightState.GREEN;

        boolean northSouthGreen =
                lights.get(0).getState() == green
                || lights.get(2).getState() == green;

        boolean eastWestGreen =
                lights.get(1).getState() == green
                || lights.get(3).getState() == green;

        return !(northSouthGreen && eastWestGreen);
    }

    public void setTrafficLights(List<TrafficLight> lights) {
        if (lights == null || lights.size() != 4) {
            throw new IllegalArgumentException(
                    "An intersection must have exactly 4 traffic lights.");
        }

        for (TrafficLight light : lights) {
            if (light == null) {
                throw new IllegalArgumentException(
                        "Traffic lights cannot be null.");
            }

            if (light.getRedDuration() > maxDuration
                    || light.getYellowDuration() > maxDuration
                    || light.getGreenDuration() > maxDuration) {
                throw new IllegalArgumentException(
                        "Traffic light durations cannot exceed the maximum "
                        + "duration of " + maxDuration + " ticks.");
            }
        }

        if (!checkTrafficLightStates(lights)) {
            throw new IllegalArgumentException(
                    "North-South and East-West cannot be green at the same time.");
        }

        trafficLights = new ArrayList<>(lights);
    }

    public void update() {
        // Move traffic using the current light states.
        moveTraffic();

        // Advance the lights for the next tick.
        updateTrafficLights();
    }

    private void moveTraffic() {
        Road[] roads = {North, East, South, West};

        // Find a road carrying traffic into this intersection.
        for (int i = 0; i < roads.length; i++) {
            Road incoming = roads[i];

            if (incoming == null
                    || incoming.getTrafficCount() == 0
                    || incoming.getEnd() != this) {
                continue;
            }

            // If traffic arrives from an entry road, its own light
            // must be green before it can enter the connecting road.
            if (incoming instanceof EntryRoad) {
                if (trafficLights.get(i).getState()
                        != TrafficLight.TrafficLightState.GREEN) {
                    continue;
                }

                Road outgoing = findConnectingRoad();

                if (outgoing != null && !outgoing.isFull()) {
                    incoming.removeTraffic();
                    outgoing.addTraffic();
                    return;
                }
            }

            // If traffic arrives from another intersection, let it
            // leave through an exit whose light is green.
            if (!(incoming instanceof EntryRoad)
                    && !(incoming instanceof ExitRoad)) {
                Road[] exits = {North, East, South, West};

                for (int j = 0; j < exits.length; j++) {
                    Road exit = exits[j];

                    if (exit instanceof ExitRoad
                            && exit.getStart() == this
                            && trafficLights.get(j).getState()
                                == TrafficLight.TrafficLightState.GREEN) {
                        incoming.removeTraffic();
                        carsExited++;
                        return;
                    }
                }
            }
        }
    }

    private Road findConnectingRoad() {
        Road[] roads = {North, East, South, West};

        for (Road road : roads) {
            if (road != null
                    && !(road instanceof EntryRoad)
                    && !(road instanceof ExitRoad)
                    && road.getStart() == this
                    && !road.isFull()) {
                return road;
            }
        }

        return null;
    }

    private void updateTrafficLights() {
        TrafficLight north = trafficLights.get(0);
        TrafficLight east = trafficLights.get(1);
        TrafficLight south = trafficLights.get(2);
        TrafficLight west = trafficLights.get(3);

        if (north.getState() == TrafficLight.TrafficLightState.GREEN
                || north.getState() == TrafficLight.TrafficLightState.YELLOW) {

            north.update();
            south.update();

            if (north.getState() == TrafficLight.TrafficLightState.RED
                    && south.getState() == TrafficLight.TrafficLightState.RED) {
                east.setState(TrafficLight.TrafficLightState.GREEN);
                west.setState(TrafficLight.TrafficLightState.GREEN);
            }
        } else {
            east.update();
            west.update();

            if (east.getState() == TrafficLight.TrafficLightState.RED
                    && west.getState() == TrafficLight.TrafficLightState.RED) {
                north.setState(TrafficLight.TrafficLightState.GREEN);
                south.setState(TrafficLight.TrafficLightState.GREEN);
            }
        }
    }
}
