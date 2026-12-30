
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EntryRoadTest {

    @Test
    void newEntryRoadStartsWithNoTraffic() {
        EntryRoad road = new EntryRoad(10, 3);

        assertEquals(0, road.getTrafficCount());
    }

    @Test
    void arrivalOccursAfterConfiguredInterval() {
        EntryRoad road = new EntryRoad(10, 3);

        road.updateArrivals();
        assertEquals(0, road.getTrafficCount());

        road.updateArrivals();
        assertEquals(0, road.getTrafficCount());

        road.updateArrivals();
        assertEquals(1, road.getTrafficCount());
    }

    @Test
    void zeroArrivalIntervalDisablesArrivals() {
        EntryRoad road = new EntryRoad(10, 0);

        for (int i = 0; i < 5; i++) {
            road.updateArrivals();
        }

        assertEquals(0, road.getTrafficCount());
    }

    @Test
    void negativeArrivalIntervalIsRejected() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new EntryRoad(10, -1)
        );
    }

    @Test
    void arrivalIntervalCanBeChanged() {
        EntryRoad road = new EntryRoad(10, 5);

        road.setArrivalInterval(2);
        road.updateArrivals();
        assertEquals(0, road.getTrafficCount());

        road.updateArrivals();
        assertEquals(1, road.getTrafficCount());
    }

    @Test
    void arrivalsNeverExceedRoadCapacity() {
        EntryRoad road = new EntryRoad(2, 1);

        for (int i = 0; i < 10; i++) {
            road.updateArrivals();
        }

        assertEquals(road.getMaxTraffic(), road.getTrafficCount());
        assertTrue(road.isFull());
    }
}
