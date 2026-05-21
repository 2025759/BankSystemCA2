package CA_2;

/** Creates Manager, Department, and Employee objects. */
public class OrganizationFactory {

    public static Manager createManager(ManagerType type) {
        if (type == ManagerType.HEAD_MANAGER) {
            return new HeadManager();
        }
        if (type == ManagerType.ASSISTANT_MANAGER) {
            return new AssistantManager();
        }
        return new TeamLead();
    }

    public static Department createDepartment(DepartmentType type) {
        if (type == DepartmentType.CUSTOMER_SERVICE) {
            return new CustomerServiceDepartment();
        }
        if (type == DepartmentType.FOREIGN_EXCHANGE) {
            return new ForeignExchangeDepartment();
        }
        return new HRDepartment();
    }

    public static Employee createEmployeeFromRecord(ApplicantRecord record) {
        String name = record.getFullName();
        String role = record.getJobTitle();
        String dept = record.getDepartment();
        String position = record.getPosition().toLowerCase();

        if (position.contains("contract")) {
            return new Maintenance(name, role, dept);
        }
        if (position.contains("intern") || position.contains("junior")) {
            return new PartTimeEmployee(name, role, dept);
        }
        return new FullTimeEmployee(name, role, dept);
    }
}
