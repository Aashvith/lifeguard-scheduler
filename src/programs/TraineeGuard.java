package programs;

// A trainee is a Guard who still has training hours to finish.
public class TraineeGuard extends Guard {

    private double trainingHoursLeft;

    public TraineeGuard(String name, double hourlyRate, double hoursPerShift, double trainingHoursLeft) {
        super(name, hourlyRate, hoursPerShift);
        this.trainingHoursLeft = trainingHoursLeft;
    }

    public double getTrainingHoursLeft() {
        return trainingHoursLeft;
    }

    public boolean isDoneTraining() {
        return trainingHoursLeft <= 0;
    }

    public String toString() {
        return getName() + " (Trainee), $" + getHourlyRate() + "/hr, " + getHours()
                + " hrs per shift, " + trainingHoursLeft + " training hrs left";
    }
}
