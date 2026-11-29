
import java.time.LocalDate;

/**
 * ApplyTrack - ApplicationManagerTest
 *
 * Tests application creation, retrieval, unique IDs,
 * status updates, searching, and filtering.
 *
 * @author Vinay Gulabani
 * @version November 29, 2026
 */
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

        manager.addApplication(
                "Jane Street",
                "Quantitative Trading Intern",
                "New York, NY",
                "https://example.com/janestreet",
                LocalDate.of(2026, 11, 29),
                ApplicationStatus.APPLIED
        );

        // Application ID lookup tests.

        check(manager.findApplicationById(1) == first,
                "Find application by valid ID");

        check(manager.findApplicationById(999) == null,
                "Find application by invalid ID");

        // Status update tests.

        check(manager.updateStatus(
                        1, ApplicationStatus.INTERVIEW),
                "Update status using valid ID");

        check(first.getStatus() == ApplicationStatus.INTERVIEW,
                "Verify updated status");

        check(!manager.updateStatus(
                        999, ApplicationStatus.OFFER),
                "Reject status update using invalid ID");

        check(!manager.updateStatus(1, null),
                "Reject null application status");

        // Search tests.

        check(manager.searchApplications("Google").size() == 1,
                "Search by company name");

        check(manager.searchApplications("GOOGLE").size() == 1,
                "Case-insensitive search");

        check(manager.searchApplications("goo").size() == 1,
                "Partial company name search");

        check(manager.searchApplications("Software").size() == 2,
                "Search by job title");

        check(manager.searchApplications("quantitative").size() == 1,
                "Partial job title search");

        check(manager.searchApplications("Nonexistent").isEmpty(),
                "Search with no matching results");

        check(manager.searchApplications("").isEmpty(),
                "Empty search input");

        check(manager.searchApplications(null).isEmpty(),
                "Null search input");

        check(manager.searchApplications("  google  ").size() == 1,
                "Search with surrounding whitespace");

        // Filter tests.

        check(manager.filterByStatus(
                        ApplicationStatus.INTERVIEW).size() == 1,
                "Filter interview applications");

        check(manager.filterByStatus(
                        ApplicationStatus.APPLIED).size() == 1,
                "Filter applied applications");

        check(manager.filterByStatus(
                        ApplicationStatus.INTERESTED).size() == 1,
                "Filter interested applications");

        check(manager.filterByStatus(
                        ApplicationStatus.OFFER).isEmpty(),
                "Filter with no matching applications");

        check(manager.filterByStatus(
                                ApplicationStatus.INTERVIEW)
                        .get(0).getId() == 1,
                "Verify correct filtered application");

        check(manager.getApplicationCount() == 3,
                "Search and filter preserve original records");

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
