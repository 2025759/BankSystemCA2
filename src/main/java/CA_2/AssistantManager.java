package CA_2;

public class AssistantManager extends Manager {

    public AssistantManager() {
        super("Assistant Manager");
    }

    @Override
    public String describeRole() {
        return "Supports the head manager and supervises team leads.";
    }
}
