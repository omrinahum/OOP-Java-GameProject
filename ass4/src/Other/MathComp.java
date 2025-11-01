// 211721477 Omri Nahum
package Other;

/**
 * The Other.MathComp class provides methods to compare double values with a certain precision.
 */
public class MathComp {

    /**
     * Compares two double values for equality within a small tolerance.
     *
     * @param a the first double value to compare.
     * @param b the second double value to compare.
     * @return true if the absolute difference between a and b is less than the tolerance; false otherwise.
     */
    public static boolean compareDoubles(double a, double b) {
        double epsilon = 1e-10;  // Tolerance for comparison
        return Math.abs(a - b) < epsilon;
    }

    /**
     * Determines if the first double value is greater than or equal to the second double value,
     * considering a small tolerance.
     *
     * @param a the first double value.
     * @param b the second double value.
     * @return true if a is greater than or approximately equal to b; false otherwise.
     */
    public static boolean isGreatOrEq(double a, double b) {
        double epsilon = 1e-10;  // Tolerance for comparison
        return (Math.abs(a - b) < epsilon || a > b);
    }

    /**
     * Determines if the first double value is less than or equal to the second double value,
     * considering a small tolerance.
     *
     * @param a the first double value.
     * @param b the second double value.
     * @return true if a is less than or approximately equal to b; false otherwise.
     */
    public static boolean isLessOrEq(double a, double b) {
        double epsilon = 1e-10;  // Tolerance for comparison
        return (Math.abs(a - b) < epsilon || a < b);
    }
}
