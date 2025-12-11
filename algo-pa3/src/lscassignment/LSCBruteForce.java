package lscassignment;

import java.util.ArrayList;

/**
 * Implements the Brute Force algorithm to solve the Longest Common Subsequence (LCS) problem.
 *
 * This method is highly inefficient for large input sizes as it generates all possible
 * subsequences of one string and checks each against the other string.
 *
 * Best used only for small input sequences (typically ≤8 characters).
 */

public class LSCBruteForce {
	
	/**
     * Finds the Longest Common Subsequence (LCS) between two input strings using brute force.
     * Generates all subsequences of A and checks each one to see if it's a subsequence of B.
     *
     * @param A the first input string
     * @param B the second input string
     * @return the longest common subsequence between A and B
     */
	
    public static String findLCS(String A, String B) {
        ArrayList<String> subsequences = generateSubsequences(A);
        String longest = "";

        for (String sub : subsequences) {
            if (isSubsequence(sub, B)) {
                if (sub.length() > longest.length()) {
                    longest = sub;
                }
            }
        }

        return longest;
    }

    /**
     * Generates all possible subsequences of a given string using recursion.
     *
     * @param str the input string
     * @return a list of all subsequences of str
     */
    
    private static ArrayList<String> generateSubsequences(String str) {
        ArrayList<String> result = new ArrayList<>();
        generateHelper(str, 0, "", result);
        return result;
    }
    
    /**
     * Recursive helper method to build subsequences.
     *
     * This method uses a binary choice at each character: include it or skip it.
     * Results are collected into the result list.
     *
     * @param str     the original string
     * @param index   the current index in str
     * @param current the current subsequence being built
     * @param result  the list to collect generated subsequences
     */

    private static void generateHelper(String str, int index, String current, ArrayList<String> result) {
        if (index == str.length()) {
            result.add(current);
            return;
        }

        
        generateHelper(str, index + 1, current + str.charAt(index), result);

        
        generateHelper(str, index + 1, current, result);
    }

    /**
     * Checks if a given string 'small' is a subsequence of string 'large'.
     *
     * This uses a simple two-pointer technique to traverse both strings.
     * A global comparison counter is incremented for each character check.
     *
     * @param small the candidate subsequence
     * @param large the full string to search within
     * @return true if small is a subsequence of large, false otherwise
     */
    
    private static boolean isSubsequence(String small, String large) {
        int i = 0, j = 0;
        while (i < small.length() && j < large.length()) {
            ComparisonCounter.increment(); // Count each character comparison
            if (small.charAt(i) == large.charAt(j)) {
                i++;
            }
            j++;
        }
        return i == small.length();
    }

}
