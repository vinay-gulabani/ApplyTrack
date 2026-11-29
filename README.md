
# ApplyTrack

A Java-based job application management system designed to help students and job seekers organize, track, and manage their job and internship applications.

**Project Status:** In Development

## Project Goal

Applying to multiple jobs and internships can make it difficult to keep track of application statuses, company information, and important dates.

ApplyTrack aims to simplify this process by providing a centralized command-line application where users can manage their applications, monitor their recruitment progress, and store application records locally.

## MVP Features

The initial version of ApplyTrack will include:

- Add new job and internship applications.
- Store company names, job titles, locations, application dates, and job links.
- View all saved applications.
- Update application statuses:
  - Interested
  - Applied
  - Interview
  - Offer
  - Rejected
- Search applications by company name or job title.
- Filter applications by status.
- Save and load application records using a local CSV file.
- Validate user input and handle common errors.

## Future Plans

The following features are planned for future versions:

- Application statistics and recruitment analytics.
- Interview notes and recruiter contact information.
- Follow-up reminders and deadline tracking.
- Editing and deleting existing application records.
- Exporting application summaries as CSV reports.

## Tech Stack

| Technology | Purpose |
|------------|---------|
| Java | Core programming language |
| Java Collections | Managing application records |
| Java Scanner | Command-line user input |
| Java LocalDate | Date management and validation |
| Java File I/O | Reading and writing application data |
| CSV | Local persistent data storage |
| IntelliJ IDEA | Development and debugging |
| Git and GitHub | Version control and documentation |

The MVP does not require external APIs, databases, or third-party libraries.

## Planned System Architecture

The application will be divided into the following components:

- `Main.java`: Program entry point and command-line menu.
- `JobApplication.java`: Represents an individual job application.
- `ApplicationManager.java`: Manages application records, status updates, searching, and filtering.
- `FileHandler.java`: Handles saving and loading application records.

## Planned Repository Structure

```text
ApplyTrack/
├── src/
│   ├── Main.java
│   ├── JobApplication.java
│   ├── ApplicationManager.java
│   └── FileHandler.java
├── tests/
├── docs/
│   ├── ApplyTrack_Eisenhower_Matrix.pdf
│   └── ApplyTrack_System_Diagram.pdf
├── data/
│   └── applications.csv
├── .gitignore
└── README.md
```

## Development Roadmap

- [x] Set up the project and development environment.
- [x] Implement the JobApplication class.
- [x] Implement application entry and display.
- [ ] Implement status updates, searching, and filtering.
- [ ] Implement CSV storage and data persistence.
- [ ] Improve input validation and error handling.
- [ ] Complete MVP testing and documentation.

## Project Documentation

- [Eisenhower Matrix](docs/ApplyTrack_Eisenhower_Matrix.pdf)
- [System Diagram](docs/ApplyTrack_System_Diagram.pdf)

## Author

Vinay Gulabani

Computer Science, Purdue University

Developed as part of a university software development course project.ApplyTrack

A Java-based job application tracker that helps students and job seekers organize applications, monitor recruitment progress, and manage important dates.

Project Goal

Applying to multiple jobs and internships can make it difficult to keep track of application statuses, interview schedules, and follow-up dates. ApplyTrack aims to simplify this process by providing a centralized application management system through a simple command-line interface.

MVP Scope (Version 1.0)

The initial version of ApplyTrack will include:

Add Applications: Record company names, job titles, locations, application dates, and job links.

View Applications: Display all saved applications and their details.

Update Application Status: Track applications through Interested, Applied, Interview, Offer, and Rejected stages.

Save and Load Data: Store application records locally in a CSV file and load them when the program starts.

Search and Filter: Find applications by company name, job title, or application status.
