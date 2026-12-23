# Study Tracker

A menu-driven Java console application to record study sessions, view them, summarise study time and export the logs to a CSV file.

## Features

- Add a study log with subject, duration and description (today's date is added automatically)
- View all study logs
- Export the logs to a CSV file
- See total study duration by date
- See total study duration by subject

## Concepts Used

- Classes, objects and encapsulation
- Collections: `ArrayList` and `TreeMap`
- Date handling with `LocalDate`
- File handling with `FileWriter`
- Exception handling with `try-with-resources`

## Requirements

Java JDK 8 or later

## How to Run

```bash
javac StudyTrackerProject.java
java StudyTrackerProject
```

## Menu

```
1 : Insert new study log
2 : View all study logs
3 : Export study log to CSV
4 : Summary of study log by date
5 : Summary of study log by subject
6 : Exit the application
```

## CSV Format

```
Date,Subject,Duration of study,Description of study
2026-12-23,Java,2.0,Practised collections
```

When asked for the file name, include the extension, for example `logs.csv`.

## Current Limitations

- Logs are kept in memory and are lost when the program closes, so export them before exiting
- Duration and menu choice must be entered as numbers
- Commas in the subject or description will split them into extra CSV columns

## Author

Samruddhi Kulkarni ([SamruddhiKulkarni123](https://github.com/SamruddhiKulkarni123))
