
# ApplyTrack

A Java-based command-line application for organizing, tracking,
and managing job and internship applications.

**Project Status:** MVP and additional Schedule feature completed.

## The Problem

Students and job seekers often apply to multiple jobs and internships
simultaneously. Keeping track of company information, application
dates, job posting links, and recruitment statuses can become
difficult when this information is scattered across spreadsheets,
emails, and different websites.

ApplyTrack addresses this problem by providing a centralized,
offline application that allows users to organize their applications,
monitor recruitment progress, and permanently store their records
without requiring an account or internet connection.

## Features

### Core MVP Features

- Add new job and internship applications.
- Store company names, job titles, locations, application dates,
  and job posting links.
- Assign a unique ID to every application.
- View all saved applications.
- Update application statuses:
  - INTERESTED
  - APPLIED
  - INTERVIEW
  - OFFER
  - REJECTED
- Search applications by company name or job title.
- Perform partial and case-insensitive searches.
- Filter applications by recruitment status.
- Automatically save and load records using a local CSV file.
- Validate user input and handle common errors.
- Preserve application records across program restarts.

### Additional Schedule Feature

Application Statistics and Recruitment Analytics:

- Display the total number of applications.
- Calculate the number of applications in each recruitment stage.
- Calculate the percentage of applications in each status.
- Display a text-based visualization of the status distribution.
- Handle empty application lists without division errors.

This feature was developed on the separate `feature/statistics`
branch after completing the original MVP. It was tested before
being merged into the main branch.

## How It Works

ApplyTrack uses a modular architecture that separates the
command-line interface, application management, data storage,
and statistical calculations.

When the application starts, it loads existing records from
a local CSV file. Users interact with the application through
a numbered command-line menu.

The ApplicationManager processes application records, while
the FileHandler handles persistent storage. Changes are
automatically saved after successful additions and status updates.

The ApplicationStatistics class calculates recruitment status
distributions using the current application records.

### System Architecture

![ApplyTrack System Architecture](docs/ApplyTrack_System_Diagram.png)

### Main Components

| Component | Responsibility |
|-----------|----------------|
| Main.java | Program entry point, menu, input validation, and user interaction |
| JobApplication.java | Represents an individual job application |
| ApplicationStatus.java | Defines the supported recruitment statuses |
| ApplicationManager.java | Manages application records, IDs, updates, searching, and filtering |
| FileHandler.java | Handles CSV encoding, decoding, saving, and loading |
| ApplicationStatistics.java | Calculates status counts, percentages, and text-based visualizations |

## Tech Stack

| Technology | Purpose |
|------------|---------|
| Java 17+ | Core programming language |
| ArrayList | In-memory application management |
| EnumMap | Recruitment status statistics |
| Scanner | Command-line user input |
| LocalDate | Date management and validation |
| URI | Job posting link validation |
| Java NIO | File operations and persistent storage |
| CSV | Local data storage |
| IntelliJ IDEA | Development and debugging |
| Git and GitHub | Version control and feature branching |

ApplyTrack uses only the Java standard library. No external
dependencies, APIs, databases, or internet connection are required
to run the application after downloading the source code.

## Installation and Setup

### Prerequisites

- Java Development Kit (JDK) 17 or later
- Git
- A terminal or command prompt

Verify your Java installation:

```bash
java -version
javac -version
```

### 1. Clone the repository

```bash
git clone https://github.com/vinay-gulabani/ApplyTrack.git
```

### 2. Navigate to the project directory

```bash
cd ApplyTrack
```

### 3. Compile the application

```bash
javac --release 17 -d out src/*.java
```

### 4. Run the application

```bash
java -cp out Main
```

Run these commands from the root of the repository.

The application automatically creates its local data file
when the first application is successfully saved.

## Example Usage

When ApplyTrack starts, the following menu is displayed:

```text
==================================
           APPLYTRACK
     Job Application Tracker
==================================
Loaded 0 saved application(s).

---------- MAIN MENU ----------
1. Add Job Application
2. View All Applications
3. Update Application Status
4. Search Applications
5. Filter Applications by Status
6. Application Statistics
7. Exit
```

### Adding an Application

Select option 1 and enter the application information.

```text
Company name: Google
Job title: Software Engineering Intern
Location: Mountain View, CA
Job posting link (optional): https://example.com/job
Application date (YYYY-MM-DD): 2026-11-29

Select application status:
1. INTERESTED
2. APPLIED
3. INTERVIEW
4. OFFER
5. REJECTED

Enter status number: 2

Application added successfully!
Application ID: 1
```

### Viewing Applications

Select option 2 to display all saved records.

```text
Total applications: 1

Application ID: 1
Company: Google
Job Title: Software Engineering Intern
Location: Mountain View, CA
Job Link: https://example.com/job
Application Date: 2026-11-29
Status: APPLIED
```

### Application Statistics

Select option 6 to view recruitment statistics.

Example output for four sample applications:

```text
========== APPLICATION STATISTICS ==========
Total applications: 4

STATUS          COUNT   PERCENTAGE
--------------------------------------------
INTERESTED          0         0.0%
APPLIED             2        50.0%  ##########
INTERVIEW           1        25.0%  #####
OFFER               1        25.0%  #####
REJECTED            0         0.0%
--------------------------------------------
```

## Data Persistence

Application records are stored locally in:

```text
data/applications.csv
```

Example CSV data:

```csv
id,companyName,jobTitle,location,jobLink,applicationDate,status
1,"Google","Software Engineering Intern","Mountain View, CA","https://example.com/job",2026-11-29,APPLIED
```

The CSV implementation supports commas, quotation marks,
and empty optional job links.

Records are automatically saved after successful modifications
and loaded when the program restarts.

Temporary files and atomic file replacement, where supported,
reduce the risk of damaging existing data during file writes.

Personal application records are excluded from version control
through the project's `.gitignore` file.

## Input Validation and Error Handling

ApplyTrack handles common invalid inputs, including:

- Invalid menu selections.
- Empty required fields.
- Invalid application IDs.
- Non-numeric application IDs.
- Incorrect date formats.
- Invalid calendar dates.
- Invalid job posting links.
- Invalid recruitment status selections.
- Missing or malformed CSV files.
- Interrupted command-line input.
- File storage errors.

If existing saved data cannot be loaded, the application reports
the error instead of silently replacing the file.

## Testing

The project includes four standalone automated test classes.

Compile the application and tests:

```bash
javac --release 17 -d out src/*.java tests/*.java
```

Run each test class:

```bash
java -cp out JobApplicationTest
java -cp out ApplicationManagerTest
java -cp out FileHandlerTest
java -cp out ApplicationStatisticsTest
```

### Test Coverage

| Test Class | Automated Checks |
|------------|------------------|
| JobApplicationTest | 8 |
| ApplicationManagerTest | 29 |
| FileHandlerTest | 20 |
| ApplicationStatisticsTest | 21 |
| Total | 78 |

The tests cover application creation, unique IDs, status updates,
searching, filtering, CSV persistence, special characters,
malformed files, statistical calculations, and empty datasets.

FileHandlerTest uses temporary files to avoid modifying
the user's actual application records.

## Repository Structure

```text
ApplyTrack/
├── src/
│   ├── Main.java
│   ├── JobApplication.java
│   ├── ApplicationStatus.java
│   ├── ApplicationManager.java
│   ├── FileHandler.java
│   └── ApplicationStatistics.java
├── tests/
│   ├── JobApplicationTest.java
│   ├── ApplicationManagerTest.java
│   ├── FileHandlerTest.java
│   └── ApplicationStatisticsTest.java
├── docs/
│   ├── ApplyTrack_Eisenhower_Matrix.pdf
│   ├── ApplyTrack_System_Diagram.pdf
│   └── ApplyTrack_System_Diagram.png
├── data/
│   └── .gitkeep
├── .gitignore
└── README.md
```

The `applications.csv` file and compiled output directory are
generated locally and are not included in version control.

## Development Roadmap

### Completed MVP

- [x] Set up the project and development environment.
- [x] Implement the JobApplication class and status enum.
- [x] Implement application entry and display.
- [x] Implement status updates, searching, and filtering.
- [x] Implement CSV storage and data persistence.
- [x] Improve input validation and error handling.
- [x] Complete MVP testing and documentation.

### Additional Schedule Feature

- [x] Create a separate statistics feature branch.
- [x] Implement application statistics and recruitment analytics.
- [x] Test statistical calculations and empty datasets.
- [x] Merge the tested statistics feature into the main branch.

### Future Improvements

- [ ] Add interview notes and recruiter contact information.
- [ ] Implement follow-up reminders and deadline tracking.
- [ ] Allow users to edit and delete existing applications.
- [ ] Export application summaries as CSV reports.
- [ ] Introduce historical recruitment analytics.

## Current Limitations

- ApplyTrack currently uses a command-line interface.
- Application records are stored locally on one device.
- Concurrent instances modifying the same CSV file are not supported.
- Statistics represent current application statuses rather than
  historical recruitment conversion rates.
- Job posting links are validated for syntax but are not checked
  for online availability.
- CSV text fields support single-line values.

## Project Documentation

- [Eisenhower Matrix](docs/ApplyTrack_Eisenhower_Matrix.pdf)
- [System Architecture Diagram](docs/ApplyTrack_System_Diagram.pdf)

## Demo

Video demonstration: Coming soon.

## Author

Vinay Gulabani

Computer Science, Purdue University

Developed as part of a university software development course project.

