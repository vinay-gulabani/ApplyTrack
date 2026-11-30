
import java.util.EnumMap;
import java.util.List;

/**
 * ApplyTrack - ApplicationStatistics
 *
 * Calculates the distribution of job applications
 * across different recruitment stages.
 *
 * @author Vinay Gulabani
 * @version November 29, 2026
 */
public class ApplicationStatistics {

    private final EnumMap<ApplicationStatus, Integer> statusCounts;
    private final int totalApplications;

    public ApplicationStatistics(
            List<JobApplication> applications) {

        statusCounts = new EnumMap<>(ApplicationStatus.class);

        totalApplications = applications.size();

        // Initialize every status so categories with no
        // applications are included in the statistics.
        for (ApplicationStatus status
                : ApplicationStatus.values()) {

            statusCounts.put(status, 0);
        }

        for (JobApplication application : applications) {

            ApplicationStatus status =
                    application.getStatus();

            statusCounts.put(
                    status,
                    statusCounts.get(status) + 1
            );
        }
    }

    public int getTotalApplications() {

        return totalApplications;
    }

    public int getCount(ApplicationStatus status) {

        return statusCounts.getOrDefault(status, 0);
    }

    public double getPercentage(ApplicationStatus status) {

        // Avoid division by zero when no applications exist.
        if (totalApplications == 0) {
            return 0.0;
        }

        return getCount(status)
                * 100.0 / totalApplications;
    }

    public String getBar(ApplicationStatus status) {

        // A maximum of 20 characters represents 100 percent.
        int barLength = (int) Math.round(
                getPercentage(status) / 5.0);

        return "#".repeat(barLength);
    }
}
