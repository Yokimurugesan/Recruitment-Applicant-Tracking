
# Git Fundamentals and Collaboration

## 1. Repository Creation

The Student Record Application was created inside the Assignment3 folder of the JavaDay1 Git repository.

A README.md file was added to describe the application, features, technologies, and execution instructions.

## 2. Feature Branch Workflow

Created a feature branch:

`feature/student-count`

Implemented a student count feature in StudentRecordApp.java.

Committed the changes:

`cb7d311 - Add student count feature`

Merged the feature branch into main using:

`git switch main`

`git merge feature/student-count`

The merge completed successfully using a fast-forward merge.

## 3. Deliberate Merge Conflict

Created two branches:

- `assignment3/conflict-a`
- `assignment3/conflict-b`

Both branches independently added and modified README.md with different descriptions.

When merging conflict-b into conflict-a, Git reported:

`CONFLICT (add/add): Merge conflict in Assignments/Assignment3/README.md`

## 4. Conflict Resolution

Opened README.md and examined the conflict markers.

Selected a combined description:

"A Java application for managing and displaying student academic records and information."

Removed the conflict markers, staged the resolved file, and committed the resolution.

Resolution commit:

`0be3a76 - Resolve README merge conflict`

## 5. Remote Repository Operations

The project uses the GitHub remote repository:

`https://github.com/Yokimurugesan/Recruitment-Applicant-Tracking.git`

Remote operations demonstrated:

- git push origin main
- git pull origin main

## 6. Git Commands Practiced

- git branch
- git switch
- git switch -c
- git add
- git commit
- git merge
- git status
- git log --oneline --graph --all
- git push
- git pull

## Conclusion

This assignment demonstrates Git repository management, feature branch development, merging, deliberate merge conflict creation, conflict resolution, and remote repository collaboration.
