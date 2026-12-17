# Lifeguard Shift Scheduler

A Java program for planning lifeguard shifts at a community pool. You add guards, create
shifts, assign guards to them, and see which shifts do not have enough staff.

A shift is staffed properly when it has at least 2 guards and at least 1 of them is a head guard.

## How to compile and run

From the project folder:

```
javac -d out src/programs/*.java
java -cp out programs.Main
```

In Eclipse, open `src/programs/Main.java` and choose Run As > Java Application.

To run the tests in Eclipse, add the JUnit 4 library (Build Path > Add Libraries > JUnit),
then right-click the `tests` package and choose Run As > JUnit Test.

## Classes

| Class | Role |
|---|---|
| `Schedulable` | Interface with `getHours()` and `getPay()` |
| `Guard` | A regular guard. The superclass, and implements `Schedulable` |
| `HeadGuard` | Extends `Guard`. Adds a bonus to each shift's pay |
| `TraineeGuard` | Extends `Guard`. Tracks training hours left |
| `Shift` | A day, a start time and an `ArrayList` of guards. Checks staffing |
| `Main` | The text menu, saving, loading and total hours |

## Features

The menu options are:

1. Add a guard, head guard or trainee
2. Create a shift (the same day and time cannot be added twice)
3. Assign a guard to a shift (a guard cannot be on the same shift twice)
4. View the schedule, with understaffed shifts marked
5. Total the guard hours across all shifts, using recursion
6. Save the schedule to `schedule.txt`
7. Load the schedule, with a message if the file is missing or damaged
8. Quit

Text that should be a number is asked for again, and so are blank names, days and times.

## Challenges and what I learned

TODO: write this section.

## More documents

- [Proposal](docs/PROPOSAL.md)
- [Test plan](docs/TEST_PLAN.md)
- [Debugging summary](docs/DEBUGGING.txt)
