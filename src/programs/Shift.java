package programs;

import java.util.ArrayList;

// One shift at the pool and the guards assigned to it.
public class Shift {

    private String day;
    private String startTime;
    private ArrayList<Guard> guards;

    public Shift(String day, String startTime) {
        this.day = day;
        this.startTime = startTime;
        this.guards = new ArrayList<Guard>();
    }

    public String getDay() {
        return day;
    }

    public String getStartTime() {
        return startTime;
    }

    public ArrayList<Guard> getGuards() {
        return guards;
    }

    public void addGuard(Guard guard) {
        guards.add(guard);
    }

    public boolean hasHeadGuard() {
        for (Guard guard : guards) {
            if (guard instanceof HeadGuard) {
                return true;
            }
        }
        return false;
    }

    // A shift needs at least 2 guards, and at least 1 of them must be a head guard
    public boolean isStaffedProperly() {
        if (guards.size() >= 2 && hasHeadGuard()) {
            return true;
        } else {
            return false;
        }
    }

    public String toString() {
        String text = day + " at " + startTime;
        if (!isStaffedProperly()) {
            text = text + "  ** UNDERSTAFFED **";
        }
        for (Guard guard : guards) {
            text = text + "\n  " + guard;
        }
        return text;
    }
}
