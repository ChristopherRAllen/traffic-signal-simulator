import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TrafficLightTest {

    @Test
    void trafficLightStartsRed() {
        TrafficLight light = new TrafficLight();

        assertEquals(TrafficLight.TrafficLightState.RED, light.getState());
    }

    @Test
    void redChangesToGreenAfter30Ticks() {
        TrafficLight light = new TrafficLight();

        for (int i = 0; i < 29; i++) {
            light.update();
        }

        assertEquals(TrafficLight.TrafficLightState.RED, light.getState());

        light.update();

        assertEquals(TrafficLight.TrafficLightState.GREEN, light.getState());
    }

    @Test
    void greenChangesToYellowAfter30Ticks() {
        TrafficLight light = new TrafficLight();
        light.setState(TrafficLight.TrafficLightState.GREEN);

        for (int i = 0; i < 29; i++) {
            light.update();
        }

        assertEquals(TrafficLight.TrafficLightState.GREEN, light.getState());

        light.update();

        assertEquals(TrafficLight.TrafficLightState.YELLOW, light.getState());
    }

    @Test
    void yellowChangesToRedAfter5Ticks() {
        TrafficLight light = new TrafficLight();
        light.setState(TrafficLight.TrafficLightState.YELLOW);

        for (int i = 0; i < 4; i++) {
            light.update();
        }

        assertEquals(TrafficLight.TrafficLightState.YELLOW, light.getState());

        light.update();

        assertEquals(TrafficLight.TrafficLightState.RED, light.getState());
    }

    @Test
    void rejectsZeroGreenDuration() {
        TrafficLight light = new TrafficLight();

        assertThrows(
            IllegalArgumentException.class,
            () -> light.setGreenDuration(0)
        );
    }

    @Test
    void rejectsNegativeYellowDuration() {
        TrafficLight light = new TrafficLight();

        assertThrows(
            IllegalArgumentException.class,
            () -> light.setYellowDuration(-5)
        );
    }

}