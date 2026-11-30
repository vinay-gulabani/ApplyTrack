
import java.time.LocalDate;
import java.util.ArrayList;

/**
 * ApplyTrack - ApplicationStatisticsTest
 *
 * Tests application counts, percentages, visualization,
 * and empty application lists.
 *
 * @author Vinay Gulabani
 * @version November 29, 2026
 */
public class ApplicationStatisticsTest {

    public static void main(String[] args) {

        ApplicationStatistics empty =
                new ApplicationStatistics(new ArrayList<>());

        check(empty.getTotalApplications() == 0,
                "Empty application count");

        check(empty.getCount(ApplicationStatus.APPLIED) == 0,
                "Empty status count");

        check(empty.getPercentage(
                        ApplicationStatus.APPLIED) == 0.0,
                "Empty percentage avoids division by zero");

        check(empty.getBar(ApplicationStatus.APPLIED).isEmpty(),
                "Empty statistics bar");

        ApplicationManager manager =
                new ApplicationManager();

        addApplication(manager, "Google",
                ApplicationStatus.APPLIED);

        addApplication(manager, "Microsoft",
                ApplicationStatus.APPLIED);

        addApplication(manager, "Jane Street",
                ApplicationStatus.INTERVIEW);

        addApplication(manager, "Amazon",
                ApplicationStatus.OFFER);

        ApplicationStatistics statistics =
                new ApplicationStatistics(
                        manager.getApplications());

        check(statistics.getTotalApplications() == 4,
                "Correct total application count");

        check(statistics.getCount(
                        ApplicationStatus.APPLIED) == 2,
                "Correct applied count");

        check(statistics.getCount(
                        ApplicationStatus.INTERVIEW) == 1,
                "Correct interview count");

        check(statistics.getCount(
                        ApplicationStatus.OFFER) == 1,
                "Correct offer count");

        check(statistics.getCount(
                        ApplicationStatus.REJECTED) == 0,
                "Correct rejected count");

        check(statistics.getCount(
                        ApplicationStatus.INTERESTED) == 0,
                "Correct interested count");

        check(statistics.getPercentage(
                        ApplicationStatus.APPLIED) == 50.0,
                "Correct applied percentage");

        check(statistics.getPercentage(
                        ApplicationStatus.INTERVIEW) == 25.0,
                "Correct interview percentage");

        check(statistics.getPercentage(
                        ApplicationStatus.OFFER) == 25.0,
                "Correct offer percentage");

        check(statistics.getPercentage(
                        ApplicationStatus.REJECTED) == 0.0,
                "Correct zero percentage");

        check(statistics.getBar(
                        ApplicationStatus.APPLIED).length() == 10,
                "Correct 50 percent visualization");

        check(statistics.getBar(
                        ApplicationStatus.INTERVIEW).length() == 5,
                "Correct 25 percent visualization");

        double percentageTotal = 0.0;

        for (ApplicationStatus status
                : ApplicationStatus.values()) {

            percentageTotal +=
                    statistics.getPercentage(status);
        }

        check(Math.abs(percentageTotal - 100.0) < 0.0001,
                "Status percentages sum to 100 percent");

        manager.updateStatus(
                1, ApplicationStatus.INTERVIEW);

        ApplicationStatistics updated =
                new ApplicationStatistics(
                        manager.getApplications());

        check(updated.getCount(
                        ApplicationStatus.APPLIED) == 1,
                "Statistics reflect updated applied count");

        check(updated.getCount(
                        ApplicationStatus.INTERVIEW) == 2,
                "Statistics reflect updated interview count");

        check(updated.getPercentage(
                        ApplicationStatus.INTERVIEW) == 50.0,
                "Statistics reflect updated percentages");

        check(manager.getApplicationCount() == 4,
                "Statistics preserve original records");

        System.out.println(
                "\nAll ApplicationStatistics tests passed!");
    }

    private static void addApplication(
            ApplicationManager manager,
            String company,
            ApplicationStatus status) {

        manager.addApplication(
                company,
                "Intern",
                "United States",
                "",
                LocalDate.of(2026, 11, 29),
                status
        );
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
