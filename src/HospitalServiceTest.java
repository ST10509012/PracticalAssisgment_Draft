import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class HospitalServiceTest {
    private HospitalService service;

    @BeforeEach
    public void setUp() {
        service = new HospitalService();
    }

    @Test
    public void testRegisterPatient() {
        Patient p = new Patient("P01", "John", "Smith", 30, "Male", "Flu", PatientCategory.Outpatient);
        assertTrue(service.registerPatient(p));
        assertEquals(1, service.getAllPatients().size());
    }

    @Test
    public void testPreventDuplicatePatientIDs() {
        Patient p1 = new Patient("P01", "John", "Smith", 30, "Male", "Flu", PatientCategory.Outpatient);
        Patient p2 = new Patient("P01", "Sadajiah", "Jones", 25, "Female", "Fever", PatientCategory.Emergency);

        service.registerPatient(p1);
        assertFalse(service.registerPatient(p2));
        assertEquals(1, service.getAllPatients().size());
    }

    @Test
    public void testSearchPatient() {
        Patient p = new Patient("P01", "John", "Smith", 30, "Male", "Flu", PatientCategory.Outpatient);
        service.registerPatient(p);

        assertNotNull(service.searchPatient("P01"));
        assertNull(service.searchPatient("P99"));
    }

    @Test
    public void testUpdatePatient() {
        Patient p = new Patient("P01", "John", "Smith", 30, "Male", "Flu", PatientCategory.Outpatient);
        service.registerPatient(p);

        boolean updated = service.updatePatient("P01", "Alexander", "Evans", 25, "Female", "Recovered");
        assertTrue(updated);
        assertEquals("Alexander", service.searchPatient("P01").getFirstName());
    }

    @Test
    public void testDeletePatient() {
        Patient p = new Patient("P01", "John", "Smith", 30, "Male", "Flu", PatientCategory.Outpatient);
        service.registerPatient(p);

        assertTrue(service.deletePatient("P01"));
        assertNull(service.searchPatient("P01"));
    }

    @Test
    public void testAllocateBed() {
        Inpatient inpatient = new Inpatient("P01", "John", "Smith", 30, "Male", "Surgery", "Ward-1", null);
        service.registerPatient(inpatient);

        assertTrue(service.allocateBed("P01", "B01"));
        assertEquals("B01", inpatient.getBedNumber());
        assertTrue(service.findBedById("B01").isOccupied());
    }

    @Test
    public void testPreventAllocatingOccupiedBed() {
        Inpatient inp1 = new Inpatient("P01", "John", "Smith", 30, "Male", "Surgery", "Ward-1", null);
        Inpatient inp2 = new Inpatient("P02", "Sadajiah", "Jones", 28, "Female", "Observation", "Ward-1", null);

        service.registerPatient(inp1);
        service.registerPatient(inp2);

        service.allocateBed("P01", "B01");
        assertFalse(service.allocateBed("P02", "B01"));
    }

    @Test
    public void testPreventBedAllocationWhenAllBedsOccupied() {
        for (int i = 1; i <= 20; i++) {
            String id = String.format("P%02d", i);
            Inpatient inp = new Inpatient(id, "Test", "User", 30, "Male", "Condition", "Ward-1", null);
            service.registerPatient(inp);

            String bedId = String.format("B%02d", i);
            service.allocateBed(id, bedId);
        }

        Inpatient extraInpatient = new Inpatient("P21", "Extra", "User", 40, "Female", "Condition", "Ward-1", null);
        service.registerPatient(extraInpatient);

        assertEquals(0, service.getAvailableBeds().size());
        assertFalse(service.allocateBed("P21", "B01"));
    }

    @Test
    public void testReleaseBed() {
        Inpatient inp = new Inpatient("P01", "John", "Smith", 30, "Male", "Surgery", "Ward-1", null);
        service.registerPatient(inp);
        service.allocateBed("P01", "B01");

        assertTrue(service.releaseBed("B01"));
        assertFalse(service.findBedById("B01").isOccupied());
        assertNull(inp.getBedNumber());
    }

    @Test
    public void testSortPatientsBySurname() {
        Patient p1 = new Patient("P01", "John", "Smith", 30, "Male", "Flu", PatientCategory.Outpatient);
        Patient p2 = new Patient("P02", "Sadajiah", "Jones", 25, "Female", "Fever", PatientCategory.Emergency);

        service.registerPatient(p1);
        service.registerPatient(p2);

        service.sortPatientsBySurname();
        assertEquals("Jones", service.getAllPatients().getFirst().getLastName());
    }
}
