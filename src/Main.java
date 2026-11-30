import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.NoSuchElementException;

public class Main {

    private final Scanner scanner;
    private final ApplicationManager manager;
    private final FileHandler fileHandler;

    public Main() throws IOException {

        fileHandler = new FileHandler("data/applications.csv");

        manager = new ApplicationManager(
                fileHandler.loadApplications());

        scanner = new Scanner(System.in);
    }

    public static void main(String[] args) {

        try {

            Main app = new Main();
            app.run();

        } catch (IOException e) {

            System.out.println(
                    "Unable to load saved applications.");

            System.out.println("Error: " + e.getMessage());

            System.out.println(
                    "Existing data has not been overwritten.");
        }
    }


    public void run() {

        boolean running = true;

        System.out.println("==================================");
        System.out.println("           APPLYTRACK");
        System.out.println("     Job Application Tracker");
        System.out.println("==================================");

        System.out.println(
                "Loaded " + manager.getApplicationCount()
                        + " saved application(s).");

        try {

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
                        updateApplicationStatus();
                        break;

                    case "4":
                        searchApplications();
                        break;

                    case "5":
                        filterApplications();
                        break;

                    case "6":
                        displayStatistics();
                        break;

                    case "7":
                        running = false;
                        break;

                    default:
                        System.out.println(
                                "Invalid choice. Please try again.");
                }
            }

        } catch (NoSuchElementException e) {

            // An interrupted input should not crash the program.
            System.out.println("\nInput ended unexpectedly.");

        } finally {

            scanner.close();

            System.out.println(
                    "\nThank you for using ApplyTrack!");
        }
    }

    private boolean saveData() {

        try {

            fileHandler.saveApplications(
                    manager.getApplications());

            return true;

        } catch (IOException e) {

            System.out.println(
                    "Unable to save application data.");

            System.out.println("Error: " + e.getMessage());

            return false;
        }
    }

    private void displayMenu() {

        System.out.println("\n---------- MAIN MENU ----------");
        System.out.println("1. Add Job Application");
        System.out.println("2. View All Applications");
        System.out.println("3. Update Application Status");
        System.out.println("4. Search Applications");
        System.out.println("5. Filter Applications by Status");
        System.out.println("6. Application Statistics");
        System.out.println("7. Exit");
        System.out.print("\nEnter your choice: ");
    }

    private void displayStatistics() {

        System.out.println(
                "\n========== APPLICATION STATISTICS ==========");

        ApplicationStatistics statistics =
                new ApplicationStatistics(
                        manager.getApplications());

        System.out.println(
                "Total applications: "
                        + statistics.getTotalApplications());

        if (statistics.getTotalApplications() == 0) {

            System.out.println(
                    "Add applications to view recruitment statistics.");

            return;
        }

        System.out.println();

        System.out.printf(
                "%-12s %8s %12s%n",
                "STATUS", "COUNT", "PERCENTAGE");

        System.out.println(
                "--------------------------------------------");

        for (ApplicationStatus status
                : ApplicationStatus.values()) {

            System.out.printf(
                    "%-12s %8d %11.1f%%  %s%n",
                    status,
                    statistics.getCount(status),
                    statistics.getPercentage(status),
                    statistics.getBar(status)
            );
        }

        System.out.println(
                "--------------------------------------------");
    }


    private void addApplication() {

        System.out.println("\n--- Add Job Application ---");

        String companyName = readRequiredInput("Company name: ");
        String jobTitle = readRequiredInput("Job title: ");
        String location = readRequiredInput("Location: ");

        String jobLink = readJobLink();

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

        if (saveData()) {

            System.out.println(
                    "\nApplication added successfully!");

            System.out.println(
                    "Application ID: " + application.getId());

        } else {

            // Undo the addition when persistent storage fails.
            manager.removeApplication(application.getId());

            System.out.println(
                    "Application was not added because saving failed.");
        }
    }

    private void viewApplications() {

        System.out.println("\n--- All Job Applications ---");

        displayApplications(manager.getApplications());
    }

    private void updateApplicationStatus() {

        System.out.println("\n--- Update Application Status ---");

        if (manager.getApplicationCount() == 0) {

            System.out.println(
                    "No applications available to update.");

            return;
        }

        displayApplications(manager.getApplications());

        int id = readPositiveInteger("Enter application ID: ");

        JobApplication application =
                manager.findApplicationById(id);

        if (application == null) {

            System.out.println("Application ID not found.");
            return;
        }

        System.out.println(
                "Company: " + application.getCompanyName());

        System.out.println(
                "Job title: " + application.getJobTitle());

        System.out.println(
                "Current status: " + application.getStatus());

        ApplicationStatus previousStatus =
                application.getStatus();

        ApplicationStatus newStatus = readStatus();

        if (manager.updateStatus(id, newStatus)) {

            if (saveData()) {

                System.out.println(
                        "\nApplication status updated successfully!");

                System.out.println("New status: " + newStatus);

            } else {

                // Restore the previous status if saving fails.
                manager.updateStatus(id, previousStatus);

                System.out.println(
                        "Status was not changed because saving failed.");
            }

        } else {

            System.out.println("Unable to update application.");
        }
    }

    private void searchApplications() {

        System.out.println("\n--- Search Applications ---");

        String keyword = readRequiredInput(
                "Enter company name or job title: ");

        ArrayList<JobApplication> results =
                manager.searchApplications(keyword);

        displayApplications(results);
    }

    private void filterApplications() {

        System.out.println("\n--- Filter Applications ---");

        ApplicationStatus status = readStatus();

        ArrayList<JobApplication> results =
                manager.filterByStatus(status);

        System.out.println("\nApplications with status: " + status);

        displayApplications(results);
    }

    private void displayApplications(
            ArrayList<JobApplication> applications) {

        if (applications.isEmpty()) {

            System.out.println("No applications found.");
            return;
        }

        System.out.println("Total applications: "
                + applications.size());

        // Reuse one display method for viewing, searching,
        // filtering, and selecting applications to update.
        for (JobApplication application : applications) {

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


    private String readJobLink() {

        while (true) {

            System.out.print("Job posting link (optional): ");

            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                return "";
            }

            try {

                URI uri = new URI(input);

                String scheme = uri.getScheme();

                if (scheme != null
                        && (scheme.equalsIgnoreCase("https")
                        || scheme.equalsIgnoreCase("http"))
                        && uri.getHost() != null) {

                    return input;
                }

            } catch (URISyntaxException e) {
                // Invalid links are handled by retrying below.
            }

            System.out.println(
                    "Enter a valid HTTP or HTTPS link, "
                            + "or leave the field blank.");
        }
    }


    private int readPositiveInteger(String prompt) {

        while (true) {

            System.out.print(prompt);

            String input = scanner.nextLine().trim();

            try {

                int number = Integer.parseInt(input);

                if (number > 0) {
                    return number;
                }

            } catch (NumberFormatException e) {
                // Retry below when the input is not an integer.
            }

            System.out.println(
                    "Please enter a positive whole number.");
        }
    }


    private LocalDate readDate() {

        while (true) {

            System.out.print(
                    "Application date (YYYY-MM-DD): ");

            String input = scanner.nextLine().trim();

            if (!input.matches("[0-9]{4}-[0-9]{2}-[0-9]{2}")) {

                System.out.println(
                        "Invalid format. Please use YYYY-MM-DD.");

                continue;
            }

            try {

                return LocalDate.parse(input);

            } catch (DateTimeParseException e) {

                System.out.println(
                        "Invalid calendar date. Please try again.");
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
