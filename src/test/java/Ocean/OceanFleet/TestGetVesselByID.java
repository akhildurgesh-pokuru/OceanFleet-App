package Ocean.OceanFleet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class TestGetVesselByID {

    @BeforeEach
    public void setUp() {
        VesselUtil.vessels.clear();
    }

    @Test
    public void getVesselByID(){
        GetVesselByID getVesselByID = new GetVesselByID();


        AddVessel addVessel = new AddVessel();
        Vessel vessel =  addVessel.addVessel(101, "vessel1", 35.0, "cube");

        assertEquals(vessel,getVesselByID.getVesselById(101));
    }

    @Test
    public void getVesselByIDNotFound(){
        GetVesselByID getVesselByID = new GetVesselByID();
        AddVessel addVessel = new AddVessel();
        addVessel.addVessel(101, "vessel1", 35.0, "cube");

        assertNull(getVesselByID.getVesselById(999));
    }

}
