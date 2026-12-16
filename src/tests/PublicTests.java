package tests;

import static org.junit.Assert.*;

import java.util.ArrayList;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

import programs.Guard;
import programs.HeadGuard;
import programs.Main;
import programs.Shift;

@FixMethodOrder(MethodSorters.NAME_ASCENDING)
public class PublicTests {

	@Test
	public void pub1Guard() {
		Guard guard = new Guard("Sam", 15, 6);
		String answer = guard + "\n";
		answer += "Pay: " + guard.getPay();

		assertEquals("Sam (Guard), $15.0/hr, 6.0 hrs per shift\nPay: 90.0", answer);
	}

	@Test
	public void pub2HeadGuardPay() {
		HeadGuard head = new HeadGuard("Ava", 18, 5, 10);
		String answer = "Pay: " + head.getPay();

		assertEquals("Pay: 100.0", answer);
	}

	@Test
	public void pub3StaffedShift() {
		Shift shift = new Shift("Monday", "9:00");
		shift.addGuard(new HeadGuard("Ava", 18, 5, 10));
		shift.addGuard(new Guard("Sam", 15, 5));
		String answer = "Staffed: " + shift.isStaffedProperly();

		assertEquals("Staffed: true", answer);
	}

	@Test
	public void pub4TotalHours() {
		Shift monday = new Shift("Monday", "9:00");
		monday.addGuard(new Guard("Sam", 15, 5));
		monday.addGuard(new Guard("Kim", 15, 5));
		Shift tuesday = new Shift("Tuesday", "9:00");
		tuesday.addGuard(new Guard("Lee", 15, 4));

		ArrayList<Shift> shifts = new ArrayList<Shift>();
		shifts.add(monday);
		shifts.add(tuesday);
		String answer = "Total: " + Main.totalHours(shifts, 0);

		assertEquals("Total: 14.0", answer);
	}
}
