# SqliteApp

A simple Android application that manages student records in a local SQLite database, with complete **CRUD** (Create, Read, Update, Delete) operations.

Developed for **CS-413: Mobile Application and Development**, Assignment 2.

## Features

- **Add Data:** save a student’s Name, Surname and Marks
- **View All:** show all records with their auto-generated IDs in a dialog
- **Update:** edit a record using its ID
- **Delete:** remove a record using its ID
- Short confirmation messages after adding, updating and deleting

## Tech Stack

| Component | Details |
|---|---|
| Language | Java |
| UI | XML layouts |
| Database | SQLite (`SQLiteOpenHelper`) |
| IDE | Android Studio |
| Build tool | Gradle 9.1.0 |
| Minimum SDK | 26 (Android 8.0) |
| Target SDK | 34 |

## Database Schema

Database: `Student.db`, table: `student_table`

| Column | Type | Description |
|---|---|---|
| `ID` | INTEGER | Primary key, auto-increment |
| `NAME` | TEXT | Student’s first name |
| `SURNAME` | TEXT | Student’s surname |
| `MARKS` | INTEGER | Marks obtained |

## Project Structure

```
app/src/main/
├── java/com/example/sqliteapp/
│   ├── MainActivity.java       # UI logic and button actions
│   └── DatabaseHelper.java     # Database and CRUD operations
├── res/
│   ├── layout/activity_main.xml
│   └── values/themes.xml
└── AndroidManifest.xml
```

## Getting Started

1. Clone or download this repository.
2. Open the project folder in Android Studio.
3. Wait for Gradle Sync to finish.
4. Run the app on an emulator or a phone with Android 8.0 or higher.

## Usage

| Action | Steps |
|---|---|
| Add | Enter Name, Surname and Marks, then tap **ADD DATA** |
| View | Tap **VIEW ALL** |
| Update | Enter the ID and all new values, then tap **UPDATE** |
| Delete | Enter the ID, then tap **DELETE** |

## Screenshots

| Main Screen | Records Dialog |
|---|---|
| <img width="702" height="1600" alt="WhatsApp Image 2026-12-10 at 8 44 02 PM" src="https://github.com/user-attachments/assets/01c6fa98-5050-4ce2-bc44-d788ad21d266" />
 | <img width="702" height="1600" alt="WhatsApp Image 2026-12-10 at 8 44 02 PM (1)" src="https://github.com/user-attachments/assets/88f608ff-c775-4110-a479-7a3f0a81eed3" />
 |
