
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Locale;


public class ApplicationManager {

    private final ArrayList<JobApplication> applications;
    private int nextId;

    public ApplicationManager() {
        applications = new ArrayList<>();
        nextId = 1;
    }

    public ApplicationManager(
            ArrayList<JobApplication> savedApplications) {

        this();

        applications.addAll(savedApplications);

        // Continue assigning IDs after the largest saved ID
        // instead of restarting the sequence at one.
        for (JobApplication application : applications) {

            if (application.getId() >= nextId) {

                nextId = application.getId() + 1;
            }
        }
    }

    public boolean removeApplication(int id) {

        JobApplication application = findApplicationById(id);

        if (application == null) {
            return false;
        }

        return applications.remove(application);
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

    public JobApplication findApplicationById(int id) {

        for (JobApplication application : applications) {

            if (application.getId() == id) {
                return application;
            }
        }

        return null;
    }

    public boolean updateStatus(
            int id, ApplicationStatus newStatus) {

        JobApplication application = findApplicationById(id);

        if (application == null || newStatus == null) {
            return false;
        }

        application.setStatus(newStatus);

        return true;
    }

    public ArrayList<JobApplication> searchApplications(
            String keyword) {

        ArrayList<JobApplication> results = new ArrayList<>();

        if (keyword == null || keyword.isBlank()) {
            return results;
        }

        // Normalize text so searches are case-insensitive.
        String searchTerm =
                keyword.trim().toLowerCase(Locale.ROOT);

        for (JobApplication application : applications) {

            String company = application.getCompanyName()
                    .toLowerCase(Locale.ROOT);

            String title = application.getJobTitle()
                    .toLowerCase(Locale.ROOT);

            if (company.contains(searchTerm)
                    || title.contains(searchTerm)) {

                results.add(application);
            }
        }

        return results;
    }

    public ArrayList<JobApplication> filterByStatus(
            ApplicationStatus status) {

        ArrayList<JobApplication> results = new ArrayList<>();

        for (JobApplication application : applications) {

            if (application.getStatus() == status) {
                results.add(application);
            }
        }

        return results;
    }
}
