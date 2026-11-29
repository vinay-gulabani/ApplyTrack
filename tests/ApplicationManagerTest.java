import java.time.LocalDate;

public class ApplicationManagerTest {

    public static void main(String[] args) {

        ApplicationManager manager =
                new ApplicationManager();

        check(manager.getApplicationCount() == 0,
                "Initially empty application list");

        JobApplication first = manager.addApplication(
                "Google",
                "Software Engineering Intern",
                "Mountain View, CA",
                "https://example.com/google",
                LocalDate.of(2026, 11, 29),
                ApplicationStatus.APPLIED
        );

        check(manager.getApplicationCount() == 1,
                "First application added");

        check(first.getId() == 1,
                "First application ID");

        JobApplication second = manager.addApplication(
                "Microsoft",
                "Software Engineering Intern",
                "Redmond, WA",
                "https://example.com/microsoft",
                LocalDate.of(2026, 11, 29),
                ApplicationStatus.INTERESTED
        );

        check(manager.getApplicationCount() == 2,
                "Second application added");

        check(second.getId() == 2,
                "Sequential application IDs");

        check(manager.getApplications().get(0)
                        .getCompanyName().equals("Google"),
                "Retrieve first application");

        check(manager.getApplications().get(1)
                        .getCompanyName().equals("Microsoft"),
                "Retrieve second application");

        manager.getApplications().clear();

        check(manager.getApplicationCount() == 2,
                "Internal list protected from external removal");

        System.out.println(
                "\nAll ApplicationManager tests passed!");
    }

    private static void check(
            boolean condition, String testName) {

        if (!condition) {
            throw new AssertionError(
                    "FAILED: " + testName);
        }

        System.out.println("PASSED: " + testName);
    }
}
