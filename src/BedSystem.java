public class BedSystem {
    String bedSystemId;
    boolean occupied;
    String assignedPatientId;

    public BedSystem(String bedId) {
        this.bedSystemId = bedId;
        this.occupied = false;
        this.assignedPatientId = null;
    }

    String getBedId() { return bedSystemId; }
    boolean isOccupied() { return occupied; }
    public void setOccupied(boolean occupied) { this.occupied = occupied; }
    String getAssignedPatientId() { return assignedPatientId; }
    public void setAssignedPatientId(String assignedPatientId) { this.assignedPatientId = assignedPatientId; }
}
