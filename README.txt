Lifeguard Shift Scheduler

This is a program for planning lifeguard shifts at a pool. You can add guards, create
shifts, assign guards to them, and see which shifts do not have enough staff.

A shift is staffed properly when it has at least 2 guards and at least 1 of them is a head guard.

How to compile and run

From the project folder:

javac -d out src/programs/*.java
java -cp out programs.Main

In Eclipse, open src/programs/Main.java and choose Run As > Java Application.

To run the tests in Eclipse, add the JUnit 4 library (Build Path > Add Libraries > JUnit),
then right-click the tests package and choose Run As > JUnit Test.

Classes

- Schedulable: Interface with getHours() and getPay()
- Guard: A regular guard. The superclass, and implements Schedulable
- HeadGuard: Extends Guard. Adds a bonus to each shift's pay
- TraineeGuard: Extends Guard. Tracks training hours left
- Shift: A day, a start time and an ArrayList of guards. Checks staffing
- Main: The text menu, saving, loading and total hours

Features

The menu options are:

1. Add a guard, head guard or trainee
2. Create a shift (the same day and time cannot be added twice)
3. Assign a guard to a shift (a guard cannot be on the same shift twice)
4. View the schedule, with understaffed shifts marked
5. Total the guard hours across all shifts, using recursion
6. Save the schedule to schedule.txt
7. Load the schedule, with a message if the file is missing or damaged
8. Quit

Whenever you input wrong stuff it keeps on asking until typed properly

Challenges and what I learned

- File input and output: I had to look up how to use file I/O. I learned that each guard and
  shift can be saved as one line of text and split apart again when loading.
- The menu: I struggled with the menu, especially understanding the helper methods. I learned
  that methods like readNumber and readChoice let the same input check be reused.
- GitHub: I struggled with setting up the git on my laptop and learned more about the committing and pushing.
 I also had my first push  rejected because my commit used my private email. I fixed it by
  using the private noreply address from GitHub.
- Eclipse: My Eclipse did not have the Git plug-in, so I pushed from PowerShell instead.


AI
- I used ai for help with the menu I struggled with the read methods so I asked it how I could it write them properly 
so I didn't have to rewrite them
- I also used ai for making the tests Junit.  

other docs

- Proposal: docs/PROPOSAL.txt
- Test plan: docs/TEST_PLAN.txt
- Debugging summary: docs/DEBUGGING.txt
