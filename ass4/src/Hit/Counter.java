// 211721477 Omri Nahum
package Hit;

/**
 * A Hit.Counter class that keeps track of a numerical count with methods to increase, decrease, and retrieve the value.
 */
public class Counter {
    private int count;

    /**
     * Constructs a Hit.Counter with an initial count of 0.
     */
    public Counter() {
        count = 0;
    }

    /**
     * Increases the counter by the specified number.
     *
     * @param number The amount to increase the count.
     */
    public void increase(int number) {
        count += number;
    }

    /**
     * Decreases the counter by the specified number.
     *
     * @param number The amount to decrease the count.
     */
    public void decrease(int number) {
        count -= number;
    }

    /**
     * Retrieves the current value of the counter.
     *
     * @return The current count value.
     */
    public int getValue() {
        return count;
    }
}
