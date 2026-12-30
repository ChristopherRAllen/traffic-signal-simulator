
public class Simulation {
    private final Map map;
    private int currentTick;

    /**
     * Creates a simulation using the provided map.
     *
     * @param map the map to simulate
     */
    public Simulation(Map map) {
        if (map == null) {
            throw new IllegalArgumentException("Map cannot be null.");
        }

        this.map = map;
        this.currentTick = 0;
    }

    /**
     * Advances the simulation by one tick.
     */
    public void tick() {
        map.update();
        currentTick++;
    }

    /**
     * Advances the simulation by the specified number of ticks.
     *
     * @param numberOfTicks number of ticks to simulate
     */
    public void run(int numberOfTicks) {
        if (numberOfTicks < 0) {
            throw new IllegalArgumentException(
                "Number of ticks cannot be negative."
            );
        }

        for (int i = 0; i < numberOfTicks; i++) {
            tick();
        }
    }

    /**
     * Returns the map used by this simulation.
     *
     * @return the simulation map
     */
    public Map getMap() {
        return map;
    }

    /**
     * Returns the number of ticks that have elapsed.
     *
     * @return current tick count
     */
    public int getCurrentTick() {
        return currentTick;
    }
}
