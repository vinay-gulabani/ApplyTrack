
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.nio.file.AtomicMoveNotSupportedException;

public class FileHandler {

    private static final String HEADER =
            "id,companyName,jobTitle,location,jobLink,applicationDate,status";

    private final Path filePath;

    public FileHandler(String fileName) {
        filePath = Path.of(fileName);
    }

    public void saveApplications(
            List<JobApplication> applications) throws IOException {

        ArrayList<String> lines = new ArrayList<>();

        lines.add(HEADER);

        for (JobApplication application : applications) {

            String line = String.join(",",
                    String.valueOf(application.getId()),
                    escapeCsv(application.getCompanyName()),
                    escapeCsv(application.getJobTitle()),
                    escapeCsv(application.getLocation()),
                    escapeCsv(application.getJobLink()),
                    application.getApplicationDate().toString(),
                    application.getStatus().name()
            );

            lines.add(line);
        }

        Path target = filePath.toAbsolutePath();

        Files.createDirectories(target.getParent());

        // Write to a temporary file first so a failed write
        // does not immediately destroy existing saved records.
        Path temporaryFile = Files.createTempFile(
                target.getParent(), "applytrack-", ".tmp");

        try {

            Files.write(
                    temporaryFile,
                    lines,
                    StandardCharsets.UTF_8
            );

            Files.move(
                    temporaryFile,
                    target,
                    StandardCopyOption.REPLACE_EXISTING
            );

        } finally {

            Files.deleteIfExists(temporaryFile);
        }
    }

    public ArrayList<JobApplication> loadApplications()
            throws IOException {

        ArrayList<JobApplication> applications =
                new ArrayList<>();

        if (Files.notExists(filePath)) {
            return applications;
        }

        List<String> lines = Files.readAllLines(
                filePath, StandardCharsets.UTF_8);

        if (lines.isEmpty()
                || !lines.get(0).equals(HEADER)) {

            throw new IOException("Invalid CSV file header.");
        }

        HashSet<Integer> usedIds = new HashSet<>();

        for (int i = 1; i < lines.size(); i++) {

            if (lines.get(i).isBlank()) {
                continue;
            }

            try {

                ArrayList<String> fields =
                        parseCsvLine(lines.get(i));

                if (fields.size() != 7) {

                    throw new IllegalArgumentException(
                            "Incorrect number of CSV fields.");
                }

                int id = Integer.parseInt(fields.get(0));

                if (id <= 0 || !usedIds.add(id)) {

                    throw new IllegalArgumentException(
                            "Invalid or duplicate application ID.");
                }

                if (fields.get(1).isBlank()
                        || fields.get(2).isBlank()
                        || fields.get(3).isBlank()) {

                    throw new IllegalArgumentException(
                            "Required application field is empty.");
                }

                JobApplication application =
                        new JobApplication(
                                id,
                                fields.get(1),
                                fields.get(2),
                                fields.get(3),
                                fields.get(4),
                                LocalDate.parse(fields.get(5)),
                                ApplicationStatus.valueOf(
                                        fields.get(6))
                        );

                applications.add(application);

            } catch (RuntimeException e) {

                throw new IOException(
                        "Invalid application record at line "
                                + (i + 1), e);
            }
        }

        return applications;
    }

    private String escapeCsv(String value) {

        if (value.contains("\n") || value.contains("\r")) {

            throw new IllegalArgumentException(
                    "CSV fields must be single-line values.");
        }

        // CSV represents quotation marks by doubling them.
        return "\"" + value.replace("\"", "\"\"") + "\"";
    }

    private ArrayList<String> parseCsvLine(String line) {

        ArrayList<String> fields = new ArrayList<>();

        StringBuilder currentField = new StringBuilder();

        boolean insideQuotes = false;
        boolean closedQuote = false;

        for (int i = 0; i < line.length(); i++) {

            char character = line.charAt(i);

            if (insideQuotes) {

                if (character == '"') {

                    if (i + 1 < line.length()
                            && line.charAt(i + 1) == '"') {

                        currentField.append('"');
                        i++;

                    } else {

                        insideQuotes = false;
                        closedQuote = true;
                    }

                } else {

                    currentField.append(character);
                }

            } else if (character == ',') {

                fields.add(currentField.toString());
                currentField.setLength(0);
                closedQuote = false;

            } else if (character == '"') {

                if (currentField.length() != 0
                        || closedQuote) {

                    throw new IllegalArgumentException(
                            "Unexpected quotation mark.");
                }

                insideQuotes = true;

            } else {

                if (closedQuote) {

                    throw new IllegalArgumentException(
                            "Unexpected character after quotation mark.");
                }

                currentField.append(character);
            }
        }

        if (insideQuotes) {

            throw new IllegalArgumentException(
                    "Unclosed CSV quotation mark.");
        }

        fields.add(currentField.toString());

        return fields;
    }
}

