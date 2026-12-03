# Git Workflow Documentation

## 1. Project Overview

This project demonstrates Git version control operations using a Java-based Student Record Application.

## 2. Initial Repository Setup

- Created the Student Record Application.
- Added README.md and .gitignore.
- Committed the initial project to the main branch.

## 3. Feature Branch Workflow

Branch: `feature/assignment3-student-count`

Implemented a student search feature.

Operations:
- Created a feature branch.
- Modified StudentRecordApp.java.
- Tested the search functionality.
- Committed the changes.
- Merged the feature branch into main.

## 4. Merge Conflict Demonstration

Created two branches from main:

- `assignment3/conflict-a`
- `assignment3/conflict-b`

Both branches modified the same project description line in README.md.

This caused a content merge conflict.

## 5. Conflict Resolution

- Inspected the conflict markers in README.md.
- Compared both branch versions.
- Combined the descriptions into one final statement.
- Removed all conflict markers.
- Committed the resolved file.
- Merged the resolution branch into main.

## 6. .gitignore

Configured .gitignore to exclude:
- Java compiled files (*.class)
- Build directories
- IDE configuration files
- Log files
- Temporary and backup files

## 7. Remote Repository Operations

The project uses GitHub as its remote repository.

Commands used:

```bash
git remote add origin <repository-url>
git push -u origin main
git pull origin main
```

## 8. Conclusion

This assignment demonstrates Java application development and practical Git operations, including commits, feature branching, merging, deliberate conflict creation, conflict resolution, and remote repository synchronization.