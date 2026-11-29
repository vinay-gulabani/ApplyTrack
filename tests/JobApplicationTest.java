import java.time.LocalDate;
public class JobApplicationTest {

    public static void main(String[] args) {

        JobApplication application = new JobApplication(
                1,
                "Google",
                "Software Engineering Intern",
                "Mountain View, CA",
                "https://example.com/job",
                LocalDate.of(2026, 11, 29),
                ApplicationStatus.APPLIED
        );

        check(application.getId() == 1,
                "Application ID");

        check(application.getCompanyName().equals("Google"),
                "Company name");

        check(application.getJobTitle().equals(
                        "Software Engineering Intern"),
                "Job title");

        check(application.getLocation().equals("Mountain View, CA"),
                "Location");

        check(application.getJobLink().equals(
                        "https://example.com/job"),
                "Job link");

        check(application.getApplicationDate().equals(
                        LocalDate.of(2026, 11, 29)),
                "Application date");

        check(application.getStatus() == ApplicationStatus.APPLIED,
                "Initial application status");

        application.setStatus(ApplicationStatus.INTERVIEW);

        check(application.getStatus() == ApplicationStatus.INTERVIEW,
                "Updated application status");

        System.out.println("\nApplication details:");
        System.out.println(application);

        System.out.println("\nAll JobApplication tests passed!");
    }

    private static void check(boolean condition, String testName) {
        if (!condition) {
            throw new AssertionError("FAILED: " + testName);
        }

        System.out.println("PASSED: " + testName);
    }
}
