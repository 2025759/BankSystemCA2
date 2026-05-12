package CA_2;

/**
 * Contract / maintenance staff — one of three Employee subtypes.
 * Keeps access-area tracking from the original Maintenance class.
 */
public class Maintenance extends Employee {

    private String[] accessAreas;

    public Maintenance(String name, String surname, int employeeId, String[] accessAreas) {
        super(name, surname, employeeId, "Maintenance");
        this.accessAreas = accessAreas;
    }

    public Maintenance(String fullName, String managerType, String departmentName) {
        super(fullName, managerType, departmentName);
        this.accessAreas = new String[] { departmentName };
    }

    public String[] getAccessAreas() {
        return accessAreas;
    }

    public void setAccessAreas(String[] accessAreas) {
        this.accessAreas = accessAreas;
    }

    @Override
    public String getEmploymentType() {
        return "Contract / Maintenance";
    }

    @Override
    public String toString() {
        if (accessAreas == null || accessAreas.length == 0) {
            return super.toString();
        }
        return super.toString() + " | Access: " + String.join(", ", accessAreas);
    }
}
