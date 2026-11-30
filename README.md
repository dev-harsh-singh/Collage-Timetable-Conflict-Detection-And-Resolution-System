College Timetable Conflict Detection and Resolution System
A Core Java console-based application for managing college timetable data and detecting scheduling conflicts. The system allows users to maintain faculty, rooms, subjects, sections and time slots, then create timetable entries while checking for faculty, room and section clashes.

The project uses Java file handling for persistent storage. It does not require an external database.
Features
1. Master data management
The application provides add, view, search, update and delete operations for:
- Faculty — faculty ID, name, email, department and specialization.
- Rooms — room ID, capacity and room type.
- Subjects — subject code, subject name and credits.
- Sections — section ID, program, semester and student strength.
- Time slots — time-slot ID, start time and end time.
2. Timetable entry management
A timetable entry connects a faculty member, room, subject, section, day and time slot.
- Add, update and delete timetable entries.
- View the complete timetable.
- View timetable entries by day.
- View timetable entries by faculty.
- View timetable entries by section.
3. Conflict detection
Before a timetable entry is added, the system checks existing entries scheduled on the same day and during an overlapping time period.

It detects:
- Faculty conflict: the same faculty member is assigned to overlapping classes.
- Room conflict: the same room is assigned to overlapping classes.
- Section conflict: the same section is assigned to overlapping classes.
An entry with detected conflicts is rejected, and the system displays the conflicting entry IDs.
4. Alternative time-slot suggestions
When a conflict prevents an entry from being added or updated, the application checks the configured time slots across the days of the week and displays combinations that do not conflict with the current timetable.
5. Reports and timetable analysis
The timetable management module also includes options for:
- Complete timetable report.
- Conflict report.
- Faculty workload calculation.
- Room utilization calculation.
- Faculty free-period search.
- Room free-period search.
- Busiest-day analysis.
6. File-based data persistence
The application loads saved records when it starts and saves the current records when the user exits.

The data is stored in plain-text, comma-separated files:
File	Stores
faculty.txt	Faculty records
room.txt	Room records
subject.txt	Subject records
section.txt	Section records
timeSlot.txt	Time-slot records
timetable.txt	Timetable entries


No MySQL or other external database is required.
Technologies and concepts
- Language: Java
- Application type: Console-based
- Storage: Java File I/O (FileReader, FileWriter, BufferedReader, BufferedWriter)
- Collections: ArrayList and HashMap
- Date and time: LocalTime and DayOfWeek from the Java Time API
- OOP concepts: classes and objects, encapsulation, inheritance, abstraction and interfaces
- Exception handling: validation of numeric input, time formats and invalid time ranges
Project structure
COLLEGE-TIMETABLE-SYSTEM/
│
├── src/
│   ├── Main.java
│   │
│   ├── Interface/
│   │   └── displayable.java
│   │
│   ├── model/
│   │   ├── person.java
│   │   ├── faculty.java
│   │   ├── room.java
│   │   ├── subject.java
│   │   ├── section.java
│   │   ├── timeSlot.java
│   │   ├── timeTableEntry.java
│   │   └── conflict.java
│   │
│   ├── management/
│   │   ├── facultyManager.java
│   │   ├── roomManager.java
│   │   ├── subjectManager.java
│   │   ├── sectionManager.java
│   │   ├── timeSlotManager.java
│   │   └── timeTableEntryManager.java
│   │
│   └── fileHandling/
│       ├── facultyFileManager.java
│       ├── roomFileManager.java
│       ├── subjectFileManager.java
│       ├── sectionFileManager.java
│       ├── timeSlotFileManager.java
│       └── timeTableFileManager.java
│
├── faculty.txt
├── room.txt
├── subject.txt
├── section.txt
├── timeSlot.txt
└── timetable.txt
Package overview
- src.model contains the classes representing the system's data.
- src.management contains the menu-driven operations and timetable logic.
- src.fileHandling contains the classes responsible for reading and writing records.
- src.Interface contains the displayable interface used by model classes.
- src.Main initializes the managers, loads saved records, displays the main menu and saves data on exit.
Requirements
- Java Development Kit (JDK) 8 or later.
- Any Java IDE, such as IntelliJ IDEA or Eclipse, or a terminal.
- No external libraries or database server are required.
The project uses LocalTime and DayOfWeek, which are available in the Java 8+ standard library.
How to run
Option 1: Run using an IDE
1. Clone or download this repository.
2. Open the project in IntelliJ IDEA or Eclipse.
3. Make sure the project SDK/JDK is configured.
4. Ensure the src directory is configured as the source folder.
5. Run Main.java (src.Main).
Option 2: Run using the terminal
Run these commands from the project root directory (the directory containing the src folder):
javac -d out src/Main.java src/Interface/*.java src/model/*.java src/management/*.java src/fileHandling/*.java
Then start the application:
java -cp out src.Main
Run the application from the project root so that the text data files are read from and written to the expected working directory.
Using the application
When the application starts, it loads the saved records and displays the main menu:
===== COLLEGE TIMETABLE SYSTEM =====
1. Faculty Management
2. Room Management
3. Subject Management
4. Section Management
5. TimeSlot Management
6. Timetable Entry Management
7. Exit Application
First add the required faculty, room, subject, section and time-slot records. Then open Timetable Entry Management to schedule classes.

For a time slot, enter time in 24-hour HH:mm format, for example:
09:00
10:00
For a timetable day, enter a day name such as MONDAY, TUESDAY or WEDNESDAY.
How conflict detection works
Two entries are considered for conflict checking when they are scheduled on the same day and their time intervals overlap.

The overlap check uses this condition:
startTime.isBefore(other.endTime)
        && other.startTime.isBefore(endTime)
If the time intervals overlap, the system compares the faculty, room and section assigned to both entries. A matching faculty, room or section produces the corresponding conflict.

For example, if the same faculty member is assigned to two classes on Monday from 09:00–10:00 and 09:30–10:30, the system detects a faculty conflict.
Data and usage notes
- The .txt files are the application's runtime data files. Keep them in the working directory when running the program if you want to retain the included records.
- If a data file does not exist, the application reports a loading error and continues with an empty collection for that category. Records are written when the application exits normally.
- The file format is comma-separated. Avoid entering commas in text fields such as names, departments, subject names or room types, because the current file readers split records on commas.
- The application saves its data when the user selects Exit Application. Close the application through the menu to allow the save operations to run.
Current scope
This is a Java console application intended as an academic project and a demonstration of object-oriented programming, collections, file handling and timetable conflict-checking logic. It does not currently provide a graphical user interface, web access, multi-user synchronization or database-backed storage.
Future improvements
Possible extensions include:
- A graphical user interface or web-based interface.
- Database integration using MySQL.
- Stronger input validation and more robust file formats.
- Automatic timetable generation and optimization.
- More detailed scheduling constraints, such as room capacity and faculty availability.
- Automated unit and integration tests.
Author
Harsh Kumar
If you find this project useful, feel free to explore the source code, run it locally and suggest improvements.
