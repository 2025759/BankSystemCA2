package CA_2;

public class PartTimeEmployee extends Employee {

    public PartTimeEmployee(String fullName, String managerType, String departmentName) {
        super(fullName, managerType, departmentName);
    }

    @Override
    public String getEmploymentType() {
        return "Part-time";
    }
}
