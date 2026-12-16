package tests;

import static org.junit.Assert.*;

import java.util.ArrayList;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

import programs.HeadGuard;
import programs.Main;
import programs.Shift;
import programs.TraineeGuard;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class ReleaseTests {

	@Test
	public void rel1HeadGuardAlone() {
		Shift shift = new Shift("Monday", "9:00");
		shift.addGuard(new HeadGuard("Ava", 18, 5, 10));
		String answer = "Staffed: " + shift.isStaffedProperly();

		assertEquals("Staffed: false", answer);
	}

	@Test
	public void rel2OnlyTrainees() {
		Shift shift = new Shift("Monday", "9:00");
		shift.addGuard(new TraineeGuard("Lee", 12, 4, 20));
		shift.addGuard(new TraineeGuard("Kim", 12, 4, 10));
		String answer = "Staffed: " + shift.isStaffedProperly();

		assertEquals("Staffed: false", answer);
	}

	@Test
	public void rel3DoneTraining() {
		TraineeGuard done = new TraineeGuard("Lee", 12, 4, 0);
		TraineeGuard notDone = new TraineeGuard("Kim", 12, 4, 10);
		String answer = done.isDoneTraining() + " " + notDone.isDoneTraining();

		assertEquals("true false", answer);
	}

	@Test
	public void rel4EmptySchedule() {
		String answer = "Total: " + Main.totalHours(new ArrayList<Shift>(), 0);

		assertEquals("Total: 0.0", answer);
	}
}
