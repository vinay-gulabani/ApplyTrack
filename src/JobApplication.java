import java.time.LocalDate;

public class JobApplication {

    private final int id;
    private final String companyName;
    private final String jobTitle;
    private final String location;
    private final String jobLink;
    private final LocalDate applicationDate;
    private ApplicationStatus status;

    public JobApplication(int id, String companyName,
                          String jobTitle, String location,
                          String jobLink, LocalDate applicationDate,
                          ApplicationStatus status) {

        this.id = id;
        this.companyName = companyName;
        this.jobTitle = jobTitle;
        this.location = location;
        this.jobLink = jobLink;
        this.applicationDate = applicationDate;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public String getLocation() {
        return location;
    }

    public String getJobLink() {
        return jobLink;
    }

    public LocalDate getApplicationDate() {
        return applicationDate;
    }

    public ApplicationStatus getStatus() {
        return status;
    }

    public void setStatus(ApplicationStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Application ID: " + id
                + "\nCompany: " + companyName
                + "\nJob Title: " + jobTitle
                + "\nLocation: " + location
                + "\nJob Link: " + jobLink
                + "\nApplication Date: " + applicationDate
                + "\nStatus: " + status;
    }
}
