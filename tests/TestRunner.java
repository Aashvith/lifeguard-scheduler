import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Scanner;

// Runs Main once for every test and checks what it printed.
// A test passes if each line of the expected file shows up, in the same order.
public class TestRunner {

    public static void main(String[] args) throws IOException, InterruptedException {
        int failed = runFolder("tests/public") + runFolder("tests/release");

        if (failed == 0) {
            System.out.println("All tests passed.");
        } else {
            System.out.println(failed + " test(s) failed.");
        }
    }

    // Runs every test in one folder and returns how many failed
    private static int runFolder(String folder) throws IOException, InterruptedException {
        System.out.println(folder);
        int failed = 0;

        for (File file : new File(folder).listFiles()) {
            if (file.getName().endsWith("_input.txt")) {
                String name = file.getName().replace("_input.txt", "");
                ArrayList<String> expected = readLines(new File(folder, name + "_expected.txt"));
                ArrayList<String> actual = runProgram(file);

                if (matches(expected, actual)) {
                    System.out.println("  PASS " + name);
                } else {
                    System.out.println("  FAIL " + name);
                    failed++;
                }
            }
        }
        return failed;
    }

    // Runs Main in a new empty folder, so tests never touch your real schedule.txt
    private static ArrayList<String> runProgram(File inputFile) throws IOException, InterruptedException {
        File workFolder = Files.createTempDirectory("scheduler-test").toFile();
        File outputFile = new File(workFolder, "output.txt");

        ProcessBuilder builder = new ProcessBuilder("java", "-cp", new File("out").getAbsolutePath(), "Main");
        builder.directory(workFolder);
        builder.redirectInput(inputFile.getAbsoluteFile());
        builder.redirectOutput(outputFile);
        builder.start().waitFor();

        return readLines(outputFile);
    }

    private static ArrayList<String> readLines(File file) throws FileNotFoundException {
        ArrayList<String> lines = new ArrayList<String>();
        Scanner scanner = new Scanner(file);
        while (scanner.hasNextLine()) {
            lines.add(scanner.nextLine().trim());
        }
        scanner.close();
        return lines;
    }

    // endsWith is used because a prompt like "Choose: " can be on the same line
    private static boolean matches(ArrayList<String> expected, ArrayList<String> actual) {
        int next = 0;
        for (String line : actual) {
            if (next < expected.size() && line.endsWith(expected.get(next))) {
                next++;
            }
        }
        return next == expected.size();
    }
}
