public class EntryRoad extends Road {
    private int arrivalInterval;
    private int ticksSinceArrival;

    public EntryRoad(int length, int arrivalInterval) {
        super(length);
        setArrivalInterval(arrivalInterval);
        this.ticksSinceArrival = 0;
    }

    public int getArrivalInterval() {
        return arrivalInterval;
    }

    public void setArrivalInterval(int arrivalInterval) {
        if (arrivalInterval < 0) {
            throw new IllegalArgumentException(
                "Arrival interval cannot be negative."
            );
        }

        this.arrivalInterval = arrivalInterval;
        this.ticksSinceArrival = 0;
    }

    public void updateArrivals() {
        if (arrivalInterval == 0 || isFull()) {
            return;
        }

        ticksSinceArrival++;

        if (ticksSinceArrival >= arrivalInterval) {
            addTraffic();
            ticksSinceArrival = 0;
        }
    }
}