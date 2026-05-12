package CA_2;

/**
 * Parent class for bank employees (abstract).
 * Based on original Employee model with name, surname, and employee ID.
 */
public abstract class Employee {

    protected String name;
    protected String surname;
    protected int employeeId;
    protected String employeeType;
    protected String departmentName;

    /** Creates an employee with separate name fields. */
    public Employee(String name, String surname, int employeeId, String employeeType) {
        this.name = name;
        this.surname = surname;
        this.employeeId = employeeId;
        this.employeeType = employeeType;
        this.departmentName = "";
    }

    /** Creates an employee from a full name and bank role details (CSV / menu). */
    public Employee(String fullName, String managerType, String departmentName) {
        int spaceIndex = fullName.indexOf(' ');
        if (spaceIndex > 0) {
            this.name = fullName.substring(0, spaceIndex).trim();
            this.surname = fullName.substring(spaceIndex + 1).trim();
        } else {
            this.name = fullName.trim();
            this.surname = "";
        }
        this.employeeId = 0;
        this.employeeType = managerType;
        this.departmentName = departmentName;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeType() {
        return employeeType;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public String getFullName() {
        return name + " " + surname;
    }

    /** Employment category used in reports and registry. */
    public abstract String getEmploymentType();

    public String getSummary() {
        return employeeId + " - " + getFullName() + " (" + getEmploymentType() + ")";
    }

    @Override
    public String toString() {
        return getSummary();
    }
}
