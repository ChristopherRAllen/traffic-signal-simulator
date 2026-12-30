
public class Main {

    public static void main(String[] args) {
        // Create the traffic map.
        Map map = SimulationSetup.createMap();

        // Create the simulation.
        Simulation simulation = new Simulation(map);

        // Run the simulation for 20 ticks.
        simulation.run(20);

        // Display the results.
        System.out.println("=== Traffic Simulation Results ===");
        System.out.println("Ticks completed: "
                + simulation.getCurrentTick());
        System.out.println("Intersections: "
                + map.getIntersections().size());
        System.out.println("Roads: "
                + map.getRoads().size());

        System.out.println("\n=== Road Traffic ===");
        for (int i = 0; i < map.getRoads().size(); i++) {
            Road road = map.getRoad(i);

            System.out.println(
                    "Road " + (i + 1)
                    + ": " + road.getTrafficCount()
                    + "/" + road.getMaxTraffic()
                    + " cars"
            );
        }

        // Display the total number of cars that exited.
        int totalCarsExited = 0;

        for (Intersection intersection : map.getIntersections()) {
            totalCarsExited += intersection.getCarsExited();
        }

        System.out.println("\nCars exited: " + totalCarsExited);
        System.out.println("\nSimulation finished.");
    }
}
