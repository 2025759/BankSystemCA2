package CA_2;

/** Parent class for bank employees. */
public abstract class Employee {

    protected String name;
    protected String surname;
    protected String managerType;
    protected String departmentName;

    public Employee(String fullName, String managerType, String departmentName) {
        int space = fullName.indexOf(' ');
        if (space > 0) {
            this.name = fullName.substring(0, space).trim();
            this.surname = fullName.substring(space + 1).trim();
        } else {
            this.name = fullName.trim();
            this.surname = "";
        }
        this.managerType = managerType;
        this.departmentName = departmentName;
    }

    public String getFullName() {
        return name + " " + surname;
    }

    public abstract String getEmploymentType();
}
