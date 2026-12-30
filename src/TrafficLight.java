public class TrafficLight {
    private TrafficLightState state = TrafficLightState.RED; // default state

    public enum TrafficLightState {
        GREEN,
        YELLOW,
        RED
    }

    private int greenDuration = 30; // default duration in ticks
    private int yellowDuration = 5; // default duration in ticks
    private int redDuration = 30; // default duration in ticks

    private int ticksRemaining = redDuration; // ticks remaining in the current state

    public void setGreenDuration(int duration) {
        validateDurations(duration);
        this.greenDuration = duration;

        if (state == TrafficLightState.GREEN) {
            this.ticksRemaining = duration;
        }
    }

    public void setYellowDuration(int duration) {
        validateDurations(duration);
        this.yellowDuration = duration;

        if (state == TrafficLightState.YELLOW) {
            this.ticksRemaining = duration;
        }
    }

    public void setRedDuration(int duration) {
        validateDurations(duration);
        this.redDuration = duration;

        if (state == TrafficLightState.RED) {
            this.ticksRemaining = duration;
        }
    }

    public int getGreenDuration() {
        return greenDuration;
    }

    public int getYellowDuration() {
        return yellowDuration;
    }

    public int getRedDuration() {
        return redDuration;
    }


    private void validateDurations(int duration) {
        if (duration <= 0) {
            throw new IllegalArgumentException("Durations must be positive integers.");
        }
    }

    public void update() {
        ticksRemaining--; // decrement ticks remaining for the current state

        if (ticksRemaining <= 0) {
            switch (state) {
                case GREEN:
                    state = TrafficLightState.YELLOW;
                    break;
                case YELLOW:
                    state = TrafficLightState.RED;

                    break;
                case RED:
                    state = TrafficLightState.GREEN;

                    break;
            }

            ticksRemaining = getDurationForState(); // reset ticks remaining for the new state
        }
    }

    private int getDurationForState() {
        switch (state) {
            case GREEN:
                return greenDuration;
            case YELLOW:
                return yellowDuration;
            case RED:
                return redDuration;
            default:
                throw new IllegalStateException("Unexpected state: " + state);
        }
    }

    public TrafficLightState getState() {
        return state;
    }

    public int getTicksRemaining() {
        return ticksRemaining;
    }

    public void setState(TrafficLightState state) {
        if (state == null) {
            throw new IllegalArgumentException("Traffic light state cannot be null.");
        }
        
        this.state = state;
        this.ticksRemaining = getDurationForState(); // reset ticks remaining for the new state
    }

}