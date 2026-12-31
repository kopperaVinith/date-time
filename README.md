# Java Date and Time API Demo

A small program that shows the basics of the `java.time` package, introduced in Java 8.

## Concepts covered

| Class | What the program does with it |
|---|---|
| `LocalDate` | Gets today’s date, creates a specific date, reads year, month and day, adds and subtracts days, checks for a leap year |
| `LocalTime` | Gets the current time, creates a specific time, reads hour, minute, second and nanosecond |
| `Period` | Calculates the years, months and days between two dates (for example, an age) |
| `ZonedDateTime` and `ZoneId` | Shows the current date and time in London and India |

## Project structure

```
.
├── dateandtime/
│   └── DateTime.java
└── README.md
```

## Requirements

JDK 8 or later.

## How to run

From the project root:

```bash
javac dateandtime/DateTime.java
java dateandtime.DateTime
```

## Sample output

Output for a run on 31 December 2026. Dates and times depend on when you run it, so values in `<...>` are placeholders.

```
2026-12-31
2025-05-31
2026
DECEMBER
31
2027-01-05
2026-12-28
false
365
<current time>
05:23:05
<hour>
<minute>
<second>
<nanosecond>
33 8 28
<London date and time>Z[Europe/London]
<India date and time>+05:30[Asia/Kolkata]
```

## Key points

- `java.time` objects are immutable. `plusDays()` and `minusDays()` return a new object and leave the original unchanged.
- `LocalDate` and `LocalTime` carry no time zone. `now()` uses the system’s default zone.
- `Period` measures date-based amounts. For time-based amounts, use `Duration`.
- London’s offset changes with daylight saving time: `Z` (UTC+0) in winter and `+01:00` in summer. India stays at `+05:30`.
