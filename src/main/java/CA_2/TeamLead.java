package CA_2;

public class TeamLead extends Manager {

    public TeamLead() {
        super("Team Lead");
    }

    @Override
    public String describeRole() {
        return "Leads a small team within a department.";
    }
}
