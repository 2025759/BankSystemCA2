package CA_2;

public class HRDepartment extends Department {

    public HRDepartment() {
        super("HR");
    }

    @Override
    public String getDepartmentCode() {
        return "HR";
    }
}
