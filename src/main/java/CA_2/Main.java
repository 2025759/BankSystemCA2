package CA_2;

import java.util.Scanner;

/** Bank Employee Management System — Student 2025759 */
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ApplicationController app = new ApplicationController(scanner);

        System.out.println("Bank Employee Management System");
        System.out.println();

        boolean running = true;
        while (running) {
            MenuOption.printMenu();
            System.out.print("Enter choice (1-7): ");

            int choice = InputValidator.readMenuChoice(scanner);
            MenuOption option = MenuOption.fromCode(choice);

            if (option == null) {
                System.out.println("Invalid option.");
                continue;
            }
            running = app.handle(option);
            System.out.println();
        }

        System.out.println("Goodbye.");
        scanner.close();
    }
}
