package CA_2;

public class FullTimeEmployee extends Employee {

    public FullTimeEmployee(String fullName, String managerType, String departmentName) {
        super(fullName, managerType, departmentName);
    }

    @Override
    public String getEmploymentType() {
        return "Full-time";
    }
}
