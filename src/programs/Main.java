package programs;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

// The text menu that runs the scheduler.
public class Main {

    private static final String FILE_NAME = "schedule.txt";

    private static Scanner input = new Scanner(System.in);
    private static ArrayList<Guard> guards = new ArrayList<Guard>();
    private static ArrayList<Shift> shifts = new ArrayList<Shift>();

    // Shows the menu until quit
    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println("1. Add guard");
            System.out.println("2. Create shift");
            System.out.println("3. Assign guard to shift");
            System.out.println("4. View schedule");
            System.out.println("5. Total hours");
            System.out.println("6. Save");
            System.out.println("7. Load");
            System.out.println("8. Quit");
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
                System.out.println("Total hours: " + totalHours(shifts, 0));
            } else if (choice.equals("6")) {
                save();
            } else if (choice.equals("7")) {
                load();
            } else if (choice.equals("8")) {
                running = false;
            } else {
                System.out.println("Please enter a number from 1 to 8.");
            }
        }

        System.out.println("Goodbye!");
    }

    // Asks for details, adds guard
    private static void addGuard() {
        String type = readText("Type (1 = Guard, 2 = Head Guard, 3 = Trainee): ");
        if (!type.equals("1") && !type.equals("2") && !type.equals("3")) {
            System.out.println("That is not a guard type.");
            return;
        }

        String name = readRequired("Name: ");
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

    // Makes a new empty shift
    private static void createShift() {
        String day = readRequired("Day: ");
        String startTime = readRequired("Start time: ");
        for (Shift shift : shifts) {
            if (shift.getDay().equalsIgnoreCase(day) && shift.getStartTime().equalsIgnoreCase(startTime)) {
                System.out.println("That shift already exists.");
                return;
            }
        }

        shifts.add(new Shift(day, startTime));
        System.out.println("Shift created.");
    }

    // Puts a guard on a shift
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

    // Prints every shift and guards
    private static void viewSchedule() {
        if (shifts.isEmpty()) {
            System.out.println("No shifts yet.");
            return;
        }
        for (Shift shift : shifts) {
            System.out.println(shift);
        }
    }

    // Recursion: hours for the shift at index, plus the hours for all the shifts after it
    public static double totalHours(ArrayList<Shift> shifts, int index) {
        // Base case: we went past the last shift
        if (index >= shifts.size()) {
            return 0;
        }

        double shiftHours = 0;
        for (Guard guard : shifts.get(index).getGuards()) {
            shiftHours = shiftHours + guard.getHours();
        }

        return shiftHours + totalHours(shifts, index + 1);
    }

    // Each line of the file is one guard or one shift, with | between the parts.
    // A shift line ends with the positions of its guards in the guard list.
    private static void save() {
        try {
            PrintWriter out = new PrintWriter(new File(FILE_NAME));

            for (Guard guard : guards) {
                String line = guard.getName() + "|" + guard.getHourlyRate() + "|" + guard.getHours();
                if (guard instanceof HeadGuard) {
                    out.println("H|" + line + "|" + ((HeadGuard) guard).getBonus());
                } else if (guard instanceof TraineeGuard) {
                    out.println("T|" + line + "|" + ((TraineeGuard) guard).getTrainingHoursLeft());
                } else {
                    out.println("G|" + line);
                }
            }

            for (Shift shift : shifts) {
                String line = "S|" + shift.getDay() + "|" + shift.getStartTime();
                for (Guard guard : shift.getGuards()) {
                    line = line + "|" + guards.indexOf(guard);
                }
                out.println(line);
            }

            out.close();
            System.out.println("Saved to " + FILE_NAME + ".");
        } catch (FileNotFoundException e) {
            System.out.println("Could not save the file.");
        }
    }

    // Replaces what is in memory with what is in the file
    private static void load() {
        try {
            Scanner file = new Scanner(new File(FILE_NAME));
            // Build new lists, keep old ones
            ArrayList<Guard> newGuards = new ArrayList<Guard>();
            ArrayList<Shift> newShifts = new ArrayList<Shift>();

            while (file.hasNextLine()) {
                String[] parts = file.nextLine().split("\\|");

                if (parts[0].equals("S")) {
                    Shift shift = new Shift(parts[1], parts[2]);
                    for (int i = 3; i < parts.length; i++) {
                        shift.addGuard(newGuards.get(Integer.parseInt(parts[i])));
                    }
                    newShifts.add(shift);
                } else {
                    newGuards.add(makeGuard(parts));
                }
            }

            file.close();
            guards = newGuards;
            shifts = newShifts;
            System.out.println("Loaded guards: " + guards.size() + ", shifts: " + shifts.size());
        } catch (FileNotFoundException e) {
            System.out.println("There is no saved file yet.");
        } catch (RuntimeException e) {
            // A bad number or missing part
            System.out.println("The saved file is damaged. Nothing was loaded.");
        }
    }

    // Turns the parts of one saved line back into the right kind of guard
    private static Guard makeGuard(String[] parts) {
        String name = parts[1];
        double rate = Double.parseDouble(parts[2]);
        double hours = Double.parseDouble(parts[3]);

        if (parts[0].equals("H")) {
            return new HeadGuard(name, rate, hours, Double.parseDouble(parts[4]));
        } else if (parts[0].equals("T")) {
            return new TraineeGuard(name, rate, hours, Double.parseDouble(parts[4]));
        } else {
            return new Guard(name, rate, hours);
        }
    }

    // Helper methods for reading what the user types

    // Asks a question, returns answer
    private static String readText(String prompt) {
        System.out.print(prompt);
        return input.nextLine().trim();
    }

    // Keeps asking until the answer is not blank and has no | (the file uses it)
    private static String readRequired(String prompt) {
        while (true) {
            String text = readText(prompt);
            if (!text.isEmpty() && !text.contains("|")) {
                return text;
            }
            System.out.println("Please type something without the | symbol.");
        }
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
