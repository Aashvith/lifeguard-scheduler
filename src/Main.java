import java.util.ArrayList;
import java.util.Scanner;

// The text menu that runs the scheduler.
public class Main {

    private static Scanner input = new Scanner(System.in);
    private static ArrayList<Guard> guards = new ArrayList<Guard>();
    private static ArrayList<Shift> shifts = new ArrayList<Shift>();

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println("1. Add guard");
            System.out.println("2. Create shift");
            System.out.println("3. Assign guard to shift");
            System.out.println("4. View schedule");
            System.out.println("5. Quit");
            String choice = readText("Choose: ");

            if (choice.equals("1")) {
                addGuard();
            } else if (choice.equals("2")) {
                createShift();
            } else if (choice.equals("3")) {
                assignGuard();
            } else if (choice.equals("4")) {
                viewSchedule();
            } else if (choice.equals("5")) {
                running = false;
            } else {
                System.out.println("Please enter a number from 1 to 5.");
            }
        }

        System.out.println("Goodbye!");
    }

    private static void addGuard() {
        String type = readText("Type (1 = Guard, 2 = Head Guard, 3 = Trainee): ");
        if (!type.equals("1") && !type.equals("2") && !type.equals("3")) {
            System.out.println("That is not a guard type.");
            return;
        }

        String name = readText("Name: ");
        double rate = readNumber("Hourly rate: ");
        double hours = readNumber("Hours per shift: ");

        if (type.equals("1")) {
            guards.add(new Guard(name, rate, hours));
        } else if (type.equals("2")) {
            double bonus = readNumber("Bonus per shift: ");
            guards.add(new HeadGuard(name, rate, hours, bonus));
        } else {
            double training = readNumber("Training hours left: ");
            guards.add(new TraineeGuard(name, rate, hours, training));
        }
        System.out.println("Added " + name + ".");
    }

    private static void createShift() {
        String day = readText("Day: ");
        String startTime = readText("Start time: ");
        shifts.add(new Shift(day, startTime));
        System.out.println("Shift created.");
    }

    private static void assignGuard() {
        if (guards.isEmpty() || shifts.isEmpty()) {
            System.out.println("Add at least one guard and one shift first.");
            return;
        }

        for (int i = 0; i < guards.size(); i++) {
            System.out.println((i + 1) + ". " + guards.get(i).getName());
        }
        int guardNumber = readChoice("Guard number: ", guards.size());

        for (int i = 0; i < shifts.size(); i++) {
            System.out.println((i + 1) + ". " + shifts.get(i).getDay() + " at " + shifts.get(i).getStartTime());
        }
        int shiftNumber = readChoice("Shift number: ", shifts.size());

        Guard guard = guards.get(guardNumber - 1);
        Shift shift = shifts.get(shiftNumber - 1);

        // The same person should not count twice toward staffing
        if (shift.getGuards().contains(guard)) {
            System.out.println(guard.getName() + " is already on that shift.");
        } else {
            shift.addGuard(guard);
            System.out.println("Assigned " + guard.getName() + ".");
        }
    }

    private static void viewSchedule() {
        if (shifts.isEmpty()) {
            System.out.println("No shifts yet.");
            return;
        }
        for (Shift shift : shifts) {
            System.out.println(shift);
        }
    }

    // Helper methods for reading what the user types

    private static String readText(String prompt) {
        System.out.print(prompt);
        return input.nextLine().trim();
    }

    // Keeps asking until the user types a number that is 0 or more
    private static double readNumber(String prompt) {
        while (true) {
            try {
                double number = Double.parseDouble(readText(prompt));
                if (number >= 0) {
                    return number;
                }
            } catch (NumberFormatException e) {
                // not a number, so fall through and ask again
            }
            System.out.println("Please enter a number, 0 or more.");
        }
    }

    // Keeps asking until the user picks a number from 1 to max
    private static int readChoice(String prompt, int max) {
        while (true) {
            double number = readNumber(prompt);
            if (number >= 1 && number <= max && number == (int) number) {
                return (int) number;
            }
            System.out.println("Pick a number from 1 to " + max + ".");
        }
    }
}
