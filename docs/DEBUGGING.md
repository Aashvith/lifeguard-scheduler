# Debugging Summary

## Bug 1: Wrong wording after loading

**What happened:** With one guard and one shift saved, loading printed
"Loaded 1 guards and 1 shifts."

**How it was found:** It showed up during testing, in the program's output.

**Cause:** The message always used the plural words, even if there was only one.

**Fix:** The message now reads "Loaded guards: 1, shifts: 1", which is correct for any number.

## Bug 2: The same shift could be made twice

**What happened:** Creating Monday at 9:00 two times made the schedule show two identical shifts.

**How it was found:** By creating the same shift twice and viewing the schedule.

**Cause:** `createShift()` added the new shift without checking the ones already in the list.

**Fix:** A loop over `shifts` now compares the day and start time. If both match, it prints
"That shift already exists." and does not add the shift.

## Tools and techniques

- Reading through the code
- Running the program with sample input
