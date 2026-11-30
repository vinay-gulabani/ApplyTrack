import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;

public class FileHandlerTest {

    public static void main(String[] args) throws IOException {

        // Use a temporary directory to avoid modifying
        // the user's real application records.
        Path testDirectory =
                Files.createTempDirectory("applytrack-test-");

        Path testFile =
                testDirectory.resolve("applications.csv");

        FileHandler fileHandler =
                new FileHandler(testFile.toString());

        try {

            check(fileHandler.loadApplications().isEmpty(),
                    "Missing file returns empty application list");

            ApplicationManager manager =
                    new ApplicationManager();

            manager.addApplication(
                    "Google",
                    "Software Engineering Intern",
                    "Mountain View, CA",
                    "https://example.com/google",
                    LocalDate.of(2026, 11, 29),
                    ApplicationStatus.APPLIED
            );

            manager.addApplication(
                    "Example, Inc.",
                    "Research \"AI\" Intern",
                    "New York, NY",
                    "",
                    LocalDate.of(2026, 11, 28),
                    ApplicationStatus.INTERVIEW
            );

            fileHandler.saveApplications(
                    manager.getApplications());

            check(Files.exists(testFile),
                    "CSV file created successfully");

            ArrayList<JobApplication> loaded =
                    fileHandler.loadApplications();

            check(loaded.size() == 2,
                    "Correct number of applications loaded");

            JobApplication first = loaded.get(0);

            JobApplication second = loaded.get(1);

            check(first.getId() == 1,
                    "Application ID preserved");

            check(first.getCompanyName().equals("Google"),
                    "Company name preserved");

            check(first.getJobTitle().equals(
                            "Software Engineering Intern"),
                    "Job title preserved");

            check(first.getLocation().equals(
                            "Mountain View, CA"),
                    "Location containing comma preserved");

            check(first.getJobLink().equals(
                            "https://example.com/google"),
                    "Job link preserved");

            check(first.getApplicationDate().equals(
                            LocalDate.of(2026, 11, 29)),
                    "Application date preserved");

            check(first.getStatus()
                            == ApplicationStatus.APPLIED,
                    "Application status preserved");

            check(second.getCompanyName().equals(
                            "Example, Inc."),
                    "Company name containing comma preserved");

            check(second.getJobTitle().equals(
                            "Research \"AI\" Intern"),
                    "Quotation marks preserved");

            check(second.getJobLink().isEmpty(),
                    "Empty optional job link preserved");

            ApplicationManager restoredManager =
                    new ApplicationManager(loaded);

            check(restoredManager.getApplicationCount() == 2,
                    "Application manager restores saved records");

            JobApplication third =
                    restoredManager.addApplication(
                            "Amazon",
                            "Software Development Intern",
                            "Seattle, WA",
                            "",
                            LocalDate.of(2026, 11, 29),
                            ApplicationStatus.INTERESTED
                    );

            check(third.getId() == 3,
                    "Sequential IDs preserved after restart");

            restoredManager.updateStatus(
                    1, ApplicationStatus.OFFER);

            fileHandler.saveApplications(
                    restoredManager.getApplications());

            ArrayList<JobApplication> updated =
                    fileHandler.loadApplications();

            check(updated.size() == 3,
                    "New application saved after reload");

            check(updated.get(0).getStatus()
                            == ApplicationStatus.OFFER,
                    "Updated status persists after saving");

            fileHandler.saveApplications(new ArrayList<>());

            check(fileHandler.loadApplications().isEmpty(),
                    "Empty application list saved and loaded");

            // Invalid files must produce an error rather
            // than silently discarding existing information.
            Files.writeString(testFile, "invalid header");

            boolean invalidFileRejected = false;

            try {

                fileHandler.loadApplications();

            } catch (IOException e) {

                invalidFileRejected = true;
            }

            check(invalidFileRejected,
                    "Invalid CSV file rejected");

            String header =
                    "id,companyName,jobTitle,location,"
                            + "jobLink,applicationDate,status";

            Files.writeString(testFile,
                    header + "\n1,Google");

            boolean malformedRecordRejected = false;

            try {

                fileHandler.loadApplications();

            } catch (IOException e) {

                malformedRecordRejected = true;
            }

            check(malformedRecordRejected,
                    "Malformed CSV record rejected");

            System.out.println(
                    "\nAll FileHandler tests passed!");

        } finally {

            Files.deleteIfExists(testFile);
            Files.deleteIfExists(testDirectory);
        }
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
