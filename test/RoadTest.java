
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RoadTest {

    @Test
    void roadStoresItsLength() {
        Road road = new Road(5);

        assertEquals(5, road.getLength());
    }

    @Test
    void roadRejectsZeroOrNegativeLength() {
        assertThrows(IllegalArgumentException.class,
            () -> new Road(0));

        assertThrows(IllegalArgumentException.class,
            () -> new Road(-1));
    }

    @Test
    void roadStartsWithZeroTraffic() {
        Road road = new Road(3);

        assertEquals(0, road.getTrafficCount());
    }

    @Test
    void maximumTrafficIsTwiceTheRoadLength() {
        Road road = new Road(5);

        assertEquals(10, road.getMaxTraffic());
    }

    @Test
    void setTrafficCountAcceptsValidValues() {
        Road road = new Road(5);

        road.setTrafficCount(4);

        assertEquals(4, road.getTrafficCount());
    }

    @Test
    void setTrafficCountRejectsInvalidValues() {
        Road road = new Road(2);

        assertThrows(IllegalArgumentException.class,
            () -> road.setTrafficCount(-1));

        assertThrows(IllegalArgumentException.class,
            () -> road.setTrafficCount(5));
    }

    @Test
    void addTrafficIncreasesTrafficWithoutExceedingCapacity() {
        Road road = new Road(1);

        road.addTraffic();
        assertEquals(1, road.getTrafficCount());

        road.addTraffic();
        assertEquals(2, road.getTrafficCount());

        road.addTraffic();
        assertEquals(2, road.getTrafficCount());
    }

    @Test
    void removeTrafficDecreasesTrafficWithoutGoingBelowZero() {
        Road road = new Road(2);

        road.addTraffic();
        road.removeTraffic();

        assertEquals(0, road.getTrafficCount());

        road.removeTraffic();

        assertEquals(0, road.getTrafficCount());
    }

    @Test
    void roadStoresStartAndEndIntersections() {
        Road road = new Road(5);
        Intersection start = new Intersection();
        Intersection end = new Intersection();

        road.setStart(start);
        road.setEnd(end);

        assertSame(start, road.getStart());
        assertSame(end, road.getEnd());
    }
}
