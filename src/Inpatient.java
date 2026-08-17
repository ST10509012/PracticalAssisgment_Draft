public class Inpatient extends Patient{
    String wardNumber;
    String bedNumber;

    public Inpatient(String patientId, String firstName, String lastName, int age, String gender,
                     String medicalCondition, String wardNumber, String bedNumber) {
        super(patientId, firstName, lastName, age, gender, medicalCondition, PatientCategory.Inpatient);
        this.wardNumber = wardNumber;
        this.bedNumber = bedNumber;
    }

    public String getWardNumber() { return wardNumber; }
    public void setWardNumber(String wardNumber) { this.wardNumber = wardNumber; }

    public String getBedNumber() { return bedNumber; }
    public void setBedNumber(String bedNumber) { this.bedNumber = bedNumber; }

    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.printf(" " + "[Inpatient Info] Ward: %-5s | Bed: %-5s%n", wardNumber, (bedNumber != null ? bedNumber : "Unassigned"));
    }
}
