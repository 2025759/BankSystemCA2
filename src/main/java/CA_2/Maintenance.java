package CA_2;

/** Contract / maintenance employee (Employee subtype). */
public class Maintenance extends Employee {

    public Maintenance(String fullName, String managerType, String departmentName) {
        super(fullName, managerType, departmentName);
    }

    @Override
    public String getEmploymentType() {
        return "Contract";
    }
}
