package edu.bsu.cs222;

import java.util.Scanner;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class LeapYearCalculator {
    @Test
    public void is2024LeapYear() {
        FindLeapYear leapYear = new FindLeapYear();
        boolean result = leapYear.isLeapYear(2024);
        Assertions.assertTrue(result);
    }
    @Test
    public void is2025LeapYear() {
        FindLeapYear leapYear = new FindLeapYear();
        boolean result = leapYear.isLeapYear(2025);
        Assertions.assertFalse(result);
    }
    @Test
    public void is2000LeapYear() {
        FindLeapYear leapYear = new FindLeapYear();
        boolean result = leapYear.isLeapYear(2000);
        Assertions.assertTrue(result);
    }
    @Test
    public void is1900LeapYear() {
        FindLeapYear leapYear = new FindLeapYear();
        boolean result = leapYear.isLeapYear(1900);
        Assertions.assertFalse(result);
    }
    @Test
    public void is2010LeapYear() {
        FindLeapYear leapYear = new FindLeapYear();
        boolean result = leapYear.isLeapYear(2010);
        Assertions.assertFalse(result);
    }

    /*@Test
    public void checkingUserLeapYear() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the year you want to check: ");
        int userLearYearInput = scanner.nextInt();
        FindLeapYear leapYear = new FindLeapYear();
        boolean result = leapYear.isLeapYear(userLearYearInput);
        System.out.println(result);
    }

     */

}
