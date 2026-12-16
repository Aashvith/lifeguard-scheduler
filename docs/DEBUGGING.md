# Debugging Summary

## Bug 1: Wrong wording after loading

**What happened:** With one guard and one shift saved, loading printed
"Loaded 1 guards and 1 shifts."

**How it was identified:** It showed up during testing, in the program's output.

**Cause:** The message always used the plural words.

**Fix:** The message now reads "Loaded guards: 1, shifts: 1", which is correct for any number.

## Bug 2: Crash when loading a damaged save file

**What happened:** If `schedule.txt` had letters where a number belonged, choosing Load
crashed the program with `NumberFormatException: For input string: "abc"`.

**How it was identified:** Reading `load()` showed that it only handled a missing file.
The crash was then reproduced by putting `abc` in place of a pay rate. The stack trace
pointed to `makeGuard`, called from `load`.

**Fix:** A second `catch` now prints "The saved file is damaged. Nothing was loaded."
The file is also read into new lists first, so the current schedule is kept if loading fails.

## Tools and techniques

- Reading through the code
- Running the program with sample input
- Reading the Java stack trace
