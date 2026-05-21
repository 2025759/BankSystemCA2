package CA_2;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/** Runs each menu option. */
public class ApplicationController {

    private final Scanner scanner;
    private final ArrayList<ApplicantRecord> addedThisSession = new ArrayList<>();

    public ApplicationController(Scanner scanner) {
        this.scanner = scanner;
    }

    public boolean handle(MenuOption option) {
        switch (option) {
            case READ_FILE:
                readFile();
                break;
            case SORT_LIST:
                sortList();
                break;
            case SEARCH_LIST:
                searchList();
                break;
            case ADD_EMPLOYEE:
                addEmployee();
                break;
            case CREATE_BINARY_TREE:
                createTree();
                break;
            case DISPLAY_BINARY_TREE:
                displayTree();
                break;
            case EXIT:
                return false;
            default:
                break;
        }
        return true;
    }

    private void readFile() {
        System.out.print("Please enter the filename to read: ");
        String filename = scanner.nextLine().trim();
        if (filename.isEmpty()) {
            filename = "Applicants_Form.txt";
        }
        if (!InputValidator.isValidFileName(filename)) {
            System.out.println("Invalid file name.");
            return;
        }

        try {
            List<ApplicantRecord> loaded = FileHandler.readApplicantsFile(filename);
            EmployeeDataStore.setRecords(loaded);
            EmployeeDataStore.clearTree();
            System.out.println("File read successfully");
            System.out.println("Records loaded: " + loaded.size());
        } catch (IOException e) {
            EmployeeDataStore.clear();
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void sortList() {
        if (!requireData()) {
            return;
        }
        System.out.println("SORT selected");

        ArrayList<ApplicantRecord> sorted = RecursiveMergeSort.sortByFullName(EmployeeDataStore.getRecords());
        EmployeeDataStore.setRecords(sorted);
        EmployeeDataStore.markSorted();

        int limit = Math.min(20, sorted.size());
        for (int i = 0; i < limit; i++) {
            System.out.println((i + 1) + ". " + sorted.get(i).getFullName());
        }
    }

    private void searchList() {
        if (!requireData()) {
            return;
        }
        System.out.println("SEARCH selected");

        String name = InputValidator.readLine(scanner, "Enter name to search: ");
        if (!InputValidator.isValidPersonName(name)) {
            System.out.println("Invalid name.");
            return;
        }

        if (!EmployeeDataStore.isSorted()) {
            ArrayList<ApplicantRecord> sorted = RecursiveMergeSort.sortByFullName(EmployeeDataStore.getRecords());
            EmployeeDataStore.setRecords(sorted);
            EmployeeDataStore.markSorted();
        }

        ApplicantRecord found = BinarySearch.searchByName(EmployeeDataStore.getRecords(), name);
        if (found == null) {
            System.out.println("Employee not found.");
            return;
        }

        System.out.println("Name: " + found.getFullName());
        System.out.println("Manager Type: " + found.getJobTitle());
        System.out.println("Department: " + found.getDepartment());
    }

    private void addEmployee() {
        String fullName = InputValidator.readLine(scanner, "Please input the employee name: ");
        if (!InputValidator.isValidFullName(fullName)) {
            System.out.println("Enter first and last name (e.g. John Smith).");
            return;
        }

        ManagerType.printOptions();
        int managerCode = InputValidator.readInt(scanner, 1, 3);
        ManagerType managerType = ManagerType.fromCode(managerCode);
        if (managerType == null) {
            return;
        }

        DepartmentType.printOptions();
        int deptCode = InputValidator.readInt(scanner, 1, 3);
        DepartmentType deptType = DepartmentType.fromCode(deptCode);
        if (deptType == null) {
            return;
        }

        String[] parts = fullName.split("\\s+", 2);
        ApplicantRecord record = new ApplicantRecord(
                parts[0], parts[1], "", "n/a", 0.0,
                deptType.getLabel(), "", managerType.getLabel(), "Bank");

        EmployeeDataStore.addRecord(record);
        addedThisSession.add(record);
        EmployeeDataStore.clearTree();

        Employee employee = OrganizationFactory.createEmployeeFromRecord(record);
        Manager manager = OrganizationFactory.createManager(managerType);
        Department department = OrganizationFactory.createDepartment(deptType);

        System.out.println("\"" + fullName + "\" has been added as \""
                + managerType.getLabel() + "\" to \"" + deptType.getLabel() + "\" successfully!");
        System.out.println(manager.describeRole());
        System.out.println("Department " + department.getDepartmentCode()
                + " | " + employee.getEmploymentType());

        showAddedRecords();
    }

    private void showAddedRecords() {
        if (addedThisSession.isEmpty()) {
            return;
        }
        System.out.println("New records this session:");
        for (ApplicantRecord r : addedThisSession) {
            System.out.println("  " + r.getFullName() + " | " + r.getJobTitle() + " | " + r.getDepartment());
        }
    }

    private void createTree() {
        if (!requireData()) {
            return;
        }
        if (EmployeeDataStore.getCount() < EmployeeBinaryTree.MINIMUM_RECORDS) {
            System.out.println("Need at least " + EmployeeBinaryTree.MINIMUM_RECORDS + " records.");
            return;
        }

        EmployeeBinaryTree tree = new EmployeeBinaryTree();
        tree.buildFromRecords(EmployeeDataStore.getRecords());
        EmployeeDataStore.setTree(tree);
        System.out.println("Binary tree created. Nodes: " + tree.getNodeCount());
    }

    private void displayTree() {
        if (!EmployeeDataStore.hasTree()) {
            System.out.println("Create the tree first (option 5).");
            return;
        }
        EmployeeBinaryTree tree = EmployeeDataStore.getTree();
        tree.displayLevelOrderTraversal();
        System.out.println("Tree height: " + tree.getHeight());
        System.out.println("Total node count: " + tree.getNodeCount());
    }

    private boolean requireData() {
        if (EmployeeDataStore.isEmpty()) {
            System.out.println("Read the file first (option 1).");
            return false;
        }
        return true;
    }
}
