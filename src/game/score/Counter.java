package game.score;

/**
 * The Counter class is used to keep track of a numerical value, allowing it to be
 * increased or decreased by a specified amount. It can be initialized with a specific
 * value or defaulted to zero.
 */
public class Counter {
    private int count;

    /**
     * Constructor for creating a Counter instance with an initial value.
     *
     * @param initialValue the initial value of the counter
     */
    public Counter(int initialValue) {
        this.count = initialValue;
    }

    /**
     * Constructor for creating a Counter instance with a default value of 0.
     */
    public Counter() {
        this(0); // default to 0 if no initial value is provided
    }

    /**
     * Increases the counter by a specified number.
     *
     * @param number the number to add to the current count
     */
    public void increase(int number) {
        this.count += number;
    }

    /**
     * Decreases the counter by a specified number.
     *
     * @param number the number to subtract from the current count
     */
    public void decrease(int number) {
        this.count -= number;
    }

    /**
     * Returns the current value of the counter.
     *
     * @return the current count
     */
    public int getValue() {
        return this.count;
    }
}
