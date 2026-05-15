package CA_2;

/** Parent class for manager roles in the bank (replaces old Management-as-Employee design). */
public abstract class Manager {

    protected String roleTitle;

    protected Manager(String roleTitle) {
        this.roleTitle = roleTitle;
    }

    public String getRoleTitle() {
        return roleTitle;
    }

    public abstract String describeRole();
}
