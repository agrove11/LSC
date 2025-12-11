package lscassignment;

/**
 * Utility class to measure execution time in milliseconds.
 *
 * This is used to time the performance of LCS algorithms (Dynamic Programming and Brute Force).
 * It uses System.nanoTime() for high-resolution time tracking.
 */

public class Timer {
	
	// Stores the time when the timer was started (in nanoseconds)
	private long startTime;
	
	/**
     * Starts the timer.
     * Records the current system time in nanoseconds.
     */
	public void start() {
        startTime = System.nanoTime();
        
	}
	
	/**
     * Stops the timer and returns the elapsed time in milliseconds.
     *
     * @return elapsed time between start() and stop() in milliseconds
     */
	public double stop() {
        long endTime = System.nanoTime();
        return (endTime - startTime) / 1_000_000.0;
        
	}

}
