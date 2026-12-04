package Ocean.OceanFleet;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

public class TestVesselUtil {

    private Scanner originalScanner;

    @BeforeEach
    public void setUp() {
        VesselUtil.vessels.clear();
        originalScanner = VesselUtil.sc;
    }

    @AfterEach
    public void tearDown() {
        VesselUtil.sc = originalScanner;
    }

    @Test
    public void testUtil(){
        AddVessel addVessel = new AddVessel();

        Vessel vessel = addVessel.addVessel(101,"vessel1",35.0,"cube");

        assertEquals(101,vessel.getVessel_id());
        assertEquals("vessel1",vessel.getName());
        assertEquals(35.0,vessel.getAverage_speed());
        assertEquals("cube",vessel.getVessel_type());
    }

    @Test
    public void testMainMenuAddRetrieveHighestAndList() {
        String input = "1 101 Titanic 25.5 Ship 1 2 101 1 3 1 4 0\n";
        VesselUtil.sc = new Scanner(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));

        VesselUtil.main(new String[0]);

        assertEquals(1, VesselUtil.vessels.size());
        Vessel added = VesselUtil.vessels.get(0);
        assertEquals(101, added.getVessel_id());
        assertEquals("Titanic", added.getName());
        assertEquals(25.5, added.getAverage_speed());
        assertEquals("Ship", added.getVessel_type());
    }

}
