# Final Project: Lifeguard Shift Scheduler

For my final project, I will build a lifeguard shift scheduler in Java for a community pool. The user
can add guards, create shifts, assign guards to shifts, and check whether each shift has enough
staff. The program will have at least five classes: Guard (a superclass), HeadGuard and
TraineeGuard (subclasses with different rules), Shift (stores an ArrayList of assigned guards),
and Main (the menu). An interface called Schedulable will define methods for getting hours and
pay, and the guard classes will implement it. The program will use loops for the menu and for
going through the shift list, conditionals to flag shifts that are understaffed or have no head
guard, a recursive method to total the hours across all shifts, and file I/O to save and load the
schedule from a text file.
