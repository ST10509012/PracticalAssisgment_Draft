import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class HospitalService {
    private List<Patient> patients;

    // 4 rows x 5 columns layout = 20 beds
    private BedSystem[][] beds;

    public HospitalService() {
        patients = new ArrayList<>();
        beds = new BedSystem[4][5];
        initializeBeds();
    }

    private void initializeBeds() {
        int count = 1;
        for (int i = 0; i < 4; i++) {
            for (int c = 0; c < 5; c++) {
                String bedId = String.format("B%02d", count++);
                beds[i][c] = new BedSystem(bedId);
            }
        }
    }

    // Feature 1: Patient Management
    public boolean registerPatient(Patient patient) {
        if (searchPatient(patient.getPatientId()) != null) {
            System.out.println("Error: Patient ID already exists.");
            return false;
        }
        patients.add(patient);
        return true;
    }

    public Patient searchPatient(String patientId) {
        for (Patient p : patients) {
            if (p.getPatientId().equalsIgnoreCase(patientId)) {
                return p;
            }
        }
        return null;
    }

    public boolean updatePatient(String patientId, String firstName, String lastName, int age, String gender, String condition) {
        Patient p = searchPatient(patientId);
        if (p == null) return false;
        p.setFirstName(firstName);
        p.setLastName(lastName);
        p.setAge(age);
        p.setGender(gender);
        p.setMedicalCondition(condition);
        return true;
    }

    public boolean deletePatient(String patientId) {
        Patient p = searchPatient(patientId);
        if (p == null) return false;

        if (p instanceof Inpatient) {
            Inpatient inp = (Inpatient) p;
            if (inp.getBedNumber() != null) {
                releaseBed(inp.getBedNumber());
            }
        }
        return patients.remove(p);
    }

    public List<Patient> getAllPatients() { return patients; }

    // Feature 2: Bed Management
    public BedSystem findBedById(String bedId) {
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 5; c++) {
                if (beds[r][c].getBedId().equalsIgnoreCase(bedId)) {
                    return beds[r][c];
                }
            }
        }
        return null;
    }

    public boolean allocateBed(String patientId, String bedId) {
        Patient p = searchPatient(patientId);
        if (p == null) {
            System.out.println("Error: Patient not found.");
            return false;
        }

        if (!(p instanceof Inpatient)) {
            System.out.println("Error: Only Inpatients can be allocated a bed.");
            return false;
        }

        BedSystem bed = findBedById(bedId);
        if (bed == null) {
            System.out.println("Error: Bed does not exist.");
            return false;
        }

        if (bed.isOccupied()) {
            System.out.println("Error: Bed is already occupied.");
            return false;
        }

        Inpatient inpatient = (Inpatient) p;
        if (inpatient.getBedNumber() != null) {
            System.out.println("Error: Patient already has a bed assigned.");
            return false;
        }

        bed.setOccupied(true);
        bed.setAssignedPatientId(patientId);
        inpatient.setBedNumber(bed.getBedId());
        return true;
    }

    public boolean releaseBed(String bedId) {
        BedSystem bed = findBedById(bedId);
        if (bed == null || !bed.isOccupied()) {
            return false;
        }

        String patientId = bed.getAssignedPatientId();
        bed.setOccupied(false);
        bed.setAssignedPatientId(null);

        if (patientId != null) {
            Patient p = searchPatient(patientId);
            if (p instanceof Inpatient) {
                ((Inpatient) p).setBedNumber(null);
            }
        }
        return true;
    }

    public void displayWardLayout() {
        System.out.println("\n--- Ward Layout (4x5) ---");
        for (int i = 0; i < 4; i++) {
            for (int c = 0; c < 5; c++) {
                BedSystem b = beds[i][c];
                String status = b.isOccupied() ? "[" + b.getBedId() + ":X]" : "[" + b.getBedId() + ":O]";
                System.out.print(status + " ");
            }
            System.out.println();
        }
        System.out.println("([O] = Available, [X] = Occupied)\n");
    }

    public List<BedSystem> getAvailableBeds() {
        List<BedSystem> list = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            for (int c = 0; c < 5; c++) {
                if (!beds[i][c].isOccupied()) list.add(beds[i][c]);
            }
        }
        return list;
    }

    public List<BedSystem> getOccupiedBeds() {
        List<BedSystem> list = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            for (int c = 0; c < 5; c++) {
                if (beds[i][c].isOccupied()) list.add(beds[i][c]);
            }
        }
        return list;
    }

    // Feature 3: Reports & Sorting
    public double getOccupancyPercentage() {
        return (getOccupiedBeds().size() / 20.0) * 100.0;
    }

    public void sortPatientsBySurname() {
        patients.sort(Comparator.comparing(Patient::getLastName, String.CASE_INSENSITIVE_ORDER));
    }

    public void sortPatientsById() {
        patients.sort(Comparator.comparing(Patient::getPatientId, String.CASE_INSENSITIVE_ORDER));
    }
}