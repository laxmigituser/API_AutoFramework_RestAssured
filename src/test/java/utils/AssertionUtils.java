package utils;


import extent_report.ExtentFactory;
import extent_report.ExtentManager;

public class AssertionUtils {
    public static void assertEquals(String actual, String expected, String message) {
        if (actual.equals(expected)) {
            ExtentFactory.getInstance().getExtent().pass("✔ " + message + " | Expected: " + expected);
        } else {
            ExtentFactory.getInstance().getExtent().fail("✘ " + message +
                    " | Expected: " + expected + " but got: " + actual);
            throw new AssertionError(message);
        }
    }
    public static void assertEquals(int actual, int expected, String message) {
        if (actual==(expected)) {
            ExtentFactory.getInstance().getExtent().pass("✔ " + message + " | Expected: " + expected);
        } else {
            ExtentFactory.getInstance().getExtent().fail("✘ " + message +
                    " | Expected: " + expected + " but got: " + actual);
            throw new AssertionError(message);
        }
    }
    public static void assertTrue(boolean condition, String message) {
        if (condition) {
            ExtentFactory.getInstance().getExtent().pass("✔ " + message + " | Expected: " + condition);
        } else {
            ExtentFactory.getInstance().getExtent().fail("✘ " + message +
                    " | Expected: " + true + " but got: " + condition);
            throw new AssertionError(message);
        }
    }
}
