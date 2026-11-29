import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {

    private final Scanner scanner;
    private final ApplicationManager manager;

    public Main() {
        scanner = new Scanner(System.in);
        manager = new ApplicationManager();
    }

    public static void main(String[] args) {
        Main app = new Main();
        app.run();
    }

    public void run() {

        boolean running = true;

        System.out.println("==================================");
        System.out.println("           APPLYTRACK");
        System.out.println("     Job Application Tracker");
        System.out.println("==================================");

        while (running) {

            displayMenu();

            if (!scanner.hasNextLine()) {
                break;
            }

            String choice = scanner.nextLine().trim();

            switch (choice) {

                case "1":
                    addApplication();
                    break;

                case "2":
                    viewApplications();
                    break;

                case "3":
                    running = false;
                    System.out.println(
                            "Thank you for using ApplyTrack!");
                    break;

                default:
                    System.out.println(
                            "Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }

    private void displayMenu() {

        System.out.println("\n---------- MAIN MENU ----------");
        System.out.println("1. Add Job Application");
        System.out.println("2. View All Applications");
        System.out.println("3. Exit");
        System.out.print("\nEnter your choice: ");
    }

    private void addApplication() {

        System.out.println("\n--- Add Job Application ---");

        String companyName = readRequiredInput("Company name: ");
        String jobTitle = readRequiredInput("Job title: ");
        String location = readRequiredInput("Location: ");

        System.out.print("Job posting link (optional): ");
        String jobLink = scanner.nextLine().trim();

        LocalDate applicationDate = readDate();

        ApplicationStatus status = readStatus();

        JobApplication application = manager.addApplication(
                companyName,
                jobTitle,
                location,
                jobLink,
                applicationDate,
                status
        );

        System.out.println("\nApplication added successfully!");
        System.out.println("Application ID: "
                + application.getId());
    }

    private void viewApplications() {

        System.out.println("\n--- All Job Applications ---");

        if (manager.getApplicationCount() == 0) {
            System.out.println("No applications found.");
            return;
        }

        System.out.println("Total applications: "
                + manager.getApplicationCount());

        for (JobApplication application
                : manager.getApplications()) {

            System.out.println("\n------------------------------");
            System.out.println(application);
        }

        System.out.println("------------------------------");
    }

    private String readRequiredInput(String prompt) {

        while (true) {

            System.out.print(prompt);

            String input = scanner.nextLine().trim();

            if (!input.isEmpty()) {
                return input;
            }

            System.out.println("This field cannot be empty.");
        }
    }

    private LocalDate readDate() {

        while (true) {

            System.out.print(
                    "Application date (YYYY-MM-DD): ");

            String input = scanner.nextLine().trim();

            try {
                return LocalDate.parse(input);

            } catch (DateTimeParseException e) {

                System.out.println(
                        "Invalid date. Please use YYYY-MM-DD.");
            }
        }
    }

    private ApplicationStatus readStatus() {

        ApplicationStatus[] statuses =
                ApplicationStatus.values();

        while (true) {

            System.out.println("\nSelect application status:");

            for (int i = 0; i < statuses.length; i++) {

                System.out.println(
                        (i + 1) + ". " + statuses[i]);
            }

            System.out.print("Enter status number: ");

            String input = scanner.nextLine().trim();

            try {

                int choice = Integer.parseInt(input);

                if (choice >= 1
                        && choice <= statuses.length) {

                    return statuses[choice - 1];
                }

            } catch (NumberFormatException e) {
                // Invalid input is handled by retrying below.
            }

            System.out.println(
                    "Invalid status. Please try again.");
        }
    }
}
