package programs;

// A head guard is a Guard who also gets a bonus each shift.
public class HeadGuard extends Guard {

    private double bonus;

    public HeadGuard(String name, double hourlyRate, double hoursPerShift, double bonus) {
        super(name, hourlyRate, hoursPerShift);
        this.bonus = bonus;
    }

    public double getBonus() {
        return bonus;
    }

    public double getPay() {
        return super.getPay() + bonus;
    }

    public String toString() {
        return getName() + " (Head Guard), $" + getHourlyRate() + "/hr, " + getHours()
                + " hrs per shift, $" + bonus + " bonus";
    }
}
