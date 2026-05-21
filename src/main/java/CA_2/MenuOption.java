package CA_2;

/** Menu options (Enum) — required by the assignment. */
public enum MenuOption {

    READ_FILE(1, "Read Applicants_Form.txt"),
    SORT_LIST(2, "SORT"),
    SEARCH_LIST(3, "SEARCH"),
    ADD_EMPLOYEE(4, "ADD RECORDS"),
    CREATE_BINARY_TREE(5, "Create Binary Tree"),
    DISPLAY_BINARY_TREE(6, "Display Binary Tree"),
    EXIT(7, "EXIT");

    private final int code;
    private final String label;

    MenuOption(int code, String label) {
        this.code = code;
        this.label = label;
    }

    public static void printMenu() {
        System.out.println("Please select an option from the following:");
        for (MenuOption o : values()) {
            System.out.println(o.code + ". " + o.label);
        }
    }

    public static MenuOption fromCode(int choice) {
        for (MenuOption o : values()) {
            if (o.code == choice) {
                return o;
            }
        }
        return null;
    }
}
