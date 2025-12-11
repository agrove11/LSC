package lscassignment;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Main class to run the Longest Common Subsequence (LCS) analysis.
 * 
 * This program reads DNA sequences from an input file, compares all unique
 * pairs using both Dynamic Programming and Brute Force approaches (if enabled),
 * and prints the resulting LCS, its length, number of comparisons, and time taken.
 * 
 * The program is designed to demonstrate correctness, asymptotic behavior, and 
 * efficiency of two LCS algorithms. It includes a toggle to enable or skip brute-force
 * comparison based on input size, helping avoid memory issues for large sequences.
 * 
 * This driver class orchestrates all components and handles user-defined inputs,
 * output reporting, and performance metrics.
 */

public class Main {

	/**
     * Driver method for the program.
     * Reads sequences, compares them pairwise using both algorithms,
     * and reports output and performance metrics.
     * 
     * @param args command-line arguments (expects one: the input file path)
     */
	
	public static void main(String[] args) {
        ArrayList<String> sequences = new ArrayList<>();
        
        
     // Ensure the input file is provided via command-line
        if (args.length < 1) {
            System.out.println("Error: Please provide the input file name as a command-line argument.");
            System.out.println("Usage: java Main input_filename.txt");
            return;
        }
        // Read sequences from the input file
        try {
            File file = new File(args[0]);
            Scanner scanner = new Scanner(file);

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();
                if (!line.isEmpty()) {
                    String[] parts = line.split("=");
                    if (parts.length == 2) {
                        String sequence = parts[1].trim();
                        sequences.add(sequence); // Store only the right-hand side (the sequence)
                    }
                }
            }

            scanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("Input file not found: " + args[0]);
            return;
        }

        Timer timer = new Timer(); // Used for tracking elapsed time

        //Brute force toggle:
        //Set this to true to run brute-force comparisons.
        //Set to false to skip brute force and avoid memory issues with long sequences
        boolean runBruteForce = true;

        // Compare every unique pair 
        for (int i = 0; i < sequences.size(); i++) {
            for (int j = i + 1; j < sequences.size(); j++) {
                String A = sequences.get(i);
                String B = sequences.get(j);

                System.out.println("-------------------------------------------------");
                System.out.println("Comparing S" + (i + 1) + " and S" + (j + 1));

                //Run Dynamic Programming LCS
                ComparisonCounter.reset();
                timer.start();
                String lcs = LSCDynamic.findLCS(A, B);
                double time = timer.stop();
                int comparisons = ComparisonCounter.getCount();

                // Output results for DP
                System.out.println("[Dynamic Programming Approach]");
                System.out.println("LCS: " + lcs);
                System.out.println("Length: " + lcs.length());
                System.out.println("Time Taken: " + time + " ms");
                System.out.println("Comparisons: " + comparisons);

                //Run Brute Force LCS (only for short sequences)
                if (runBruteForce && A.length() <= 12 && B.length() <= 12) {
                    ComparisonCounter.reset();
                    timer.start();
                    String lcsBrute = LSCBruteForce.findLCS(A, B);
                    double timeBrute = timer.stop();
                    int comparisonsBrute = ComparisonCounter.getCount();
                    
                    // Output results for Brute Force
                    System.out.println("[Brute Force Approach]");
                    System.out.println("LCS: " + lcsBrute);
                    System.out.println("Length: " + lcsBrute.length());
                    System.out.println("Time Taken: " + timeBrute + " ms");
                    System.out.println("Comparisons: " + comparisonsBrute);
                    
                    // Skip brute force for large inputs and notify user
                } else if (runBruteForce) {
                    System.out.println("[Brute Force Approach Skipped — Input too large]");
                }
            }
        }

        System.out.println("-------------------------------------------------");
    }
	
	

}
