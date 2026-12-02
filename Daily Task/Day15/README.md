# Day15 – Optional and Date-Time API

## Overview
This project demonstrates Java Optional and Date-Time API concepts through a Subscription Calculator application.

## Features
- Optional-based subscription lookup.
- Safe handling of missing values.
- Subscription expiry date calculation.
- Remaining days calculation.
- Seven-day grace period calculation.
- IST and UTC timezone conversion.
- Date and time formatting.

## Concepts Covered

### Optional
- Optional.of()
- Optional.ofNullable()
- Optional.empty()
- map()
- flatMap()
- orElse()
- orElseGet()
- orElseThrow()

### Date-Time API
- LocalDate
- LocalDateTime
- ZonedDateTime
- Duration
- Period
- DateTimeFormatter
- ZoneId
- ChronoUnit

## Project Structure
```text
Day15/
├── src/
│   └── optional/
│       └── SubscriptionCalculator.java
├── README.md
└── .gitignore
```

## Run Instructions
```powershell
javac -d out src\optional\SubscriptionCalculator.java
java -cp out optional.SubscriptionCalculator
```

## Testing
Successfully tested the application.

- Subscription lookup using Optional.
- Remaining days and grace period calculation.
- Date formatting.
- IST to UTC conversion.

## Status
Completed and tested.