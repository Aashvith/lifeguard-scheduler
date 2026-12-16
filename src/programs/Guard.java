package programs;

// A regular lifeguard. This is the superclass for the other guard types.
public class Guard implements Schedulable {

    private String name;
    private double hourlyRate;
    private double hoursPerShift;

    public Guard(String name, double hourlyRate, double hoursPerShift) {
        this.name = name;
        this.hourlyRate = hourlyRate;
        this.hoursPerShift = hoursPerShift;
    }

    public String getName() {
        return name;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public double getHours() {
        return hoursPerShift;
    }

    public double getPay() {
        return hourlyRate * hoursPerShift;
    }

    public String toString() {
        return name + " (Guard), $" + hourlyRate + "/hr, " + hoursPerShift + " hrs per shift";
    }
}
