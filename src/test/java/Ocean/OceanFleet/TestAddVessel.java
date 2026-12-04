package Ocean.OceanFleet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;

public class TestAddVessel {

    @BeforeEach
    public void setUp() {
        VesselUtil.vessels.clear();
    }

    @Test
    public void testAddVesselReturnsVesselAndStoresInList() {
        AddVessel addVessel = new AddVessel();

        Vessel vessel = addVessel.addVessel(101, "vessel1", 35.0, "cube");

        assertNotNull(vessel);
        assertEquals(101, vessel.getVessel_id());
        assertEquals("vessel1", vessel.getName());
        assertEquals(35.0, vessel.getAverage_speed());
        assertEquals("cube", vessel.getVessel_type());
        assertEquals(1, VesselUtil.vessels.size());
        assertSame(vessel, VesselUtil.vessels.get(0));
    }

    @Test
    public void testAddMultipleVessels() {
        AddVessel addVessel = new AddVessel();

        Vessel v1 = addVessel.addVessel(101, "vessel1", 35.0, "cube");
        Vessel v2 = addVessel.addVessel(102, "vessel2", 42.5, "cargo");

        assertEquals(2, VesselUtil.vessels.size());
        assertSame(v1, VesselUtil.vessels.get(0));
        assertSame(v2, VesselUtil.vessels.get(1));
    }
}
