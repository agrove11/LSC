package lscassignment;

/**
 * Utility class to track the number of character comparisons performed
 * during LCS calculations.
 *
 * This is useful for evaluating algorithmic cost and efficiency,
 * particularly when comparing brute force and dynamic programming approaches.
 *
 * All methods are static, so no instance of this class is needed.
 */

public class ComparisonCounter {
	
	// Holds the current count of character comparisons
	private static int count = 0;

	
	/**
     * Resets the comparison count to zero.
     * Should be called before starting a new comparison operation.
     */
	public static void reset() {
        count = 0;
    }
	
	
	/**
     * Increments the comparison count by one.
     * Call this method whenever a character comparison is made.
     */
	public static void increment() {
        count++;
    }
	
	
	/**
     * Returns the current number of comparisons made.
     *
     * @return the comparison count
     */
	public static int getCount() {
        return count;
    }


}
