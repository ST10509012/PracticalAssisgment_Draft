import java.util.Scanner;

public class Main {
    public static HospitalService service = new HospitalService();
    public static Scanner scanner = new Scanner(System.in);

    public static void main() {
        boolean exit = false;
        while (!exit) {
            printMenu();
            System.out.print("Enter choice: ");
            String input = scanner.nextLine();
            switch (input) {
                case "1" -> registerPatient();
                case "2" -> searchPatient();
                case "3" -> updatePatient();
                case "4" -> deletePatient();
                case "5" -> displayAllPatients();
                case "6" -> allocateBed();
                case "7" -> releaseBed();
                case "8" -> service.displayWardLayout();
                case "9" -> displayReports();
                case "10" -> sortPatients();
                case "0" -> {
                    exit = true;
                    System.out.println("Exiting System...");
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    // MAIN MENU
    private static void printMenu() {
        System.out.println("---------- MediCare Hospital Admission System -----------");
        System.out.println("1. Register Patient");
        System.out.println("2. Search Patient");
        System.out.println("3. Update Patient");
        System.out.println("4. Delete Patient");
        System.out.println("5. Display All Patients");
        System.out.println("6. Allocate Bed");
        System.out.println("7. Release Bed");
        System.out.println("8. Display Ward Layout");
        System.out.println("9. Display Reports");
        System.out.println("10. Sort Patient List");
        System.out.println("0. Exit");
        System.out.println("_________________________________________________________");
    }

    // PATIENT'S REGISTERATION
    private static void registerPatient() {
        System.out.print("Enter Patient ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter First Name: ");
        String fn = scanner.nextLine();
        System.out.print("Enter Last Name: ");
        String ln = scanner.nextLine();
        System.out.print("Enter Age: ");
        int age = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter Gender: ");
        String gender = scanner.nextLine();
        System.out.print("Enter Medical Condition: ");
        String cond = scanner.nextLine();

        System.out.println("Category (1: INPATIENT, 2: OUTPATIENT, 3: EMERGENCY): ");
        int catChoice = Integer.parseInt(scanner.nextLine());

        Patient patient;
        if (catChoice == 1) {
            patient = new Inpatient(id, fn, ln, age, gender, cond, "Ward-1", null);
        } else if (catChoice == 2) {
            patient = new Patient(id, fn, ln, age, gender, cond, PatientCategory.Outpatient);
        } else {
            patient = new Patient(id, fn, ln, age, gender, cond, PatientCategory.Emergency);
        }

        if (service.registerPatient(patient)) {
            System.out.println("Patient registered successfully!");
        }
    }

    // SEARCH PATIENT
    private static void searchPatient() {
        System.out.print("Enter Patient ID to Search: ");
        String id = scanner.nextLine();
        Patient p = service.searchPatient(id);
        if (p != null) {
            p.displayDetails();
        } else {
            System.out.println("Patient not found.");
        }
    }

    // PATIENT'S UPDATE
    private static void updatePatient() {
        System.out.print("Enter Patient ID to Update: ");
        String id = scanner.nextLine();
        System.out.print("New First Name: ");
        String fn = scanner.nextLine();
        System.out.print("New Last Name: ");
        String ln = scanner.nextLine();
        System.out.print("New Age: ");
        int age = Integer.parseInt(scanner.nextLine());
        System.out.print("New Gender: ");
        String gender = scanner.nextLine();
        System.out.print("New Condition: ");
        String cond = scanner.nextLine();

        if (service.updatePatient(id, fn, ln, age, gender, cond)) {
            System.out.println("Patient details updated successfully!");
        } else {
            System.out.println("Update failed. Patient ID not found.");
        }
    }

    // DELETE PATIENT
    private static void deletePatient() {
        System.out.print("Enter Patient ID to Delete: ");
        String id = scanner.nextLine();
        if (service.deletePatient(id)) {
            System.out.println("Patient deleted.");
        } else {
            System.out.println("Patient ID not found.");
        }
    }

    // ALL PATIENTS
    private static void displayAllPatients() {
        if (service.getAllPatients().isEmpty()) {
            System.out.println("No patients registered.");
            return;
        }
        for (Patient p : service.getAllPatients()) {
            p.displayDetails();
        }
    }

    // BED ALLOCATION
    private static void allocateBed() {
        System.out.print("Enter Inpatient ID: ");
        String pid = scanner.nextLine();
        System.out.print("Enter Bed ID (e.g. B01): ");
        String bid = scanner.nextLine();

        if (service.allocateBed(pid, bid)) {
            System.out.println("Bed successfully allocated!");
        }
    }


    // BED RELEASE
    private static void releaseBed() {
        System.out.print("Enter Bed ID to Release (e.g. B01): ");
        String bid = scanner.nextLine();
        if (service.releaseBed(bid)) {
            System.out.println("Bed released successfully.");
        } else {
            System.out.println("Release failed. Bed is not occupied or invalid ID.");
        }
    }


    // REPORTS
    private static void displayReports() {
        System.out.println("--- WARD REPORTS ---");
        System.out.println("Total Registered Patients: " + service.getAllPatients().size());
        System.out.println("Total Occupied Beds: " + service.getOccupiedBeds().size());
        System.out.println("Total Available Beds: " + service.getAvailableBeds().size());
        System.out.printf("Ward Occupancy Percentage: %.2f%%\n", service.getOccupancyPercentage());
    }


    // PATIENT'S SORT
    private static void sortPatients() {
        System.out.print("Sort by (1: Surname, 2: Patient ID): ");
        String choice = scanner.nextLine();
        if (choice.equals("1")) {
            service.sortPatientsBySurname();
            System.out.println("Patients sorted by surname.");
        } else if (choice.equals("2")) {
            service.sortPatientsById();
            System.out.println("Patients sorted by ID.");
        }
    }
}