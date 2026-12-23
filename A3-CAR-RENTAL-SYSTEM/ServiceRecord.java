public class ServiceRecord {

    private String recordId;
    private String mechanicName;
    private double serviceCost;

    public ServiceRecord(String recordId, String mechanicName, double serviceCost) {
        this.recordId = recordId;
        this.mechanicName = mechanicName;
        this.serviceCost = serviceCost;
    }

    // Fixed getter name (was setRecordId in Assignment 2)
    public String getRecordId() { return recordId; }
    public void setRecordId(String recordId) { this.recordId = recordId; }

    public String getMechanicName() { return mechanicName; }
    public void setMechanicName(String mechanicName) { this.mechanicName = mechanicName; }

    public double getServiceCost() { return serviceCost; }
    public void setServiceCost(double serviceCost) { this.serviceCost = serviceCost; }

    public String getServiceLog() {
        return "\n--- WORKSHOP SERVICE RECORD ---\n"
                + "Record ID     : " + recordId + "\n"
                + "Mechanic Name : " + mechanicName + "\n"
                + String.format("Service Fee   : RM %.2f%n", serviceCost)
                + "-------------------------------\n";
    }

    public void displayServiceLog() {
        System.out.println(getServiceLog());
    }
}