import java.time.LocalDate;
import java.util.ArrayList;

public class ApplicationManager {

    private final ArrayList<JobApplication> applications;
    private int nextId;

    public ApplicationManager() {
        applications = new ArrayList<>();
        nextId = 1;
    }

    public JobApplication addApplication(
            String companyName,
            String jobTitle,
            String location,
            String jobLink,
            LocalDate applicationDate,
            ApplicationStatus status) {

        JobApplication application = new JobApplication(
                nextId,
                companyName,
                jobTitle,
                location,
                jobLink,
                applicationDate,
                status
        );

        applications.add(application);

        // Sequential IDs distinguish applications even when
        // their company names and job titles are identical.
        nextId++;

        return application;
    }

    public ArrayList<JobApplication> getApplications() {
        return new ArrayList<>(applications);
    }

    public int getApplicationCount() {
        return applications.size();
    }
}
