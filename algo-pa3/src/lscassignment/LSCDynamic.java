package lscassignment;

/**
 * Implements the Dynamic Programming algorithm to solve the Longest Common Subsequence (LCS) problem.
 *
 * This is an efficient, scalable approach that uses a 2D table to store intermediate results,
 * avoiding redundant computations typical of brute-force methods.
 *
 * Time Complexity: O(m * n)
 * Space Complexity: O(m * n)
 * 
 * This algorithm is particularly suited for large biological sequence analysis, such as DNA alignment.
 */

public class LSCDynamic {
	
	/**
     * Finds the Longest Common Subsequence (LCS) between two input strings using dynamic programming.
     *
     * @param A the first input string
     * @param B the second input string
     * @return the LCS string found between A and B
     */
	
    public static String findLCS(String A, String B) {
        int m = A.length();
        int n = B.length();

        
        // Create a 2D DP table where dp[i][j] stores LCS length of A[0..i-1] and B[0..j-1]
        int[][] dp = new int[m + 1][n + 1];

        
        // Fill the DP table bottom-up
        for (int i = 0; i <= m; i++) {
            for (int j = 0; j <= n; j++) {
                if (i == 0 || j == 0) {
                    dp[i][j] = 0; 
                } else {
                    
                    ComparisonCounter.increment(); 
                    // If characters match, increment from top-left diagonal
                    if (A.charAt(i - 1) == B.charAt(j - 1)) {
                        dp[i][j] = dp[i - 1][j - 1] + 1;
                    } else {
                    	// Otherwise, take the max from left or top cell
                        dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                    }
                }
            }
        }

        // Reconstruct the LCS string by tracing back from dp[m][n]
        int i = m, j = n;
        StringBuilder lcs = new StringBuilder();

        while (i > 0 && j > 0) {
            ComparisonCounter.increment();
            if (A.charAt(i - 1) == B.charAt(j - 1)) {
                lcs.insert(0, A.charAt(i - 1)); // Add to front
                i--;
                j--;
            } else if (dp[i - 1][j] > dp[i][j - 1]) {
                i--;
            } else {
                j--;
            }
        }

        return lcs.toString();
    }
	
}
