
public class Road {
    private int length;
    private int trafficCount = 0;
    private Intersection start;
    private Intersection end;
    private int maxTraffic;

    public Road(int length) {
        if (length <= 0) {
            throw new IllegalArgumentException(
                "Length must be a positive integer."
            );
        }

        this.length = length;
        this.maxTraffic = length * 2;
    }

    public int getLength() {
        return length;
    }

    public int getTrafficCount() {
        return trafficCount;
    }

    public int getMaxTraffic() {
        return maxTraffic;
    }

    public Intersection getStart() {
        return start;
    }

    public Intersection getEnd() {
        return end;
    }

    public void setStart(Intersection start) {
        this.start = start;
    }

    public void setEnd(Intersection end) {
        this.end = end;
    }

    public boolean isFull() {
        return trafficCount >= maxTraffic;
    }

    public void addTraffic() {
        if (trafficCount < maxTraffic) {
            trafficCount++;
        }
    }

    public void removeTraffic() {
        if (trafficCount > 0) {
            trafficCount--;
        }
    }

    public void setTrafficCount(int trafficCount) {
        if (trafficCount < 0 || trafficCount > maxTraffic) {
            throw new IllegalArgumentException(
                "Traffic count must be between 0 and " + maxTraffic
            );
        }

        this.trafficCount = trafficCount;
    }
}
