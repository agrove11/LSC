Programming Project 3: Longest Common Subsequence (LCS)

Project Overview: This project implements two algorithms to solve the Longest Common Subsequence (LCS) problem:

	1. Dynamic Programming (efficient)
	2. Brute Force (for comparison with small datasets)

	It compares all unique pairs of sequences from an input file and reports:
	- The LCS result
	- LCS length
	- Number of character comparisons
	- Time taken in milliseconds

	This project highlights asymptotic efficiency and the practical challenges of algorithm scalability.


Project Structure:

project-folder/
│── src/
│   └── lscassignment/
│       ├── ComparisonCounter.java  
│       ├── LSCBruteForce.java  
│       ├── LSCDynamic.java  
│       ├── Main.java  
│       ├── Timer.java  
│
├── input/
│   ├── DynamicLab2Input.txt
│   ├── TestCase-DP-LargeDataSet.txt
│   ├── TestCase-DP-MidSizeDataSet.txt
│   ├── TestCase-DP-SmallDataSet.txt
│   ├── TestCase-DPvsBruteForce.txt  
├── output/
│   ├── DynamicLabOutput.txt
│   ├── DynamicLabOutput-DPvsBruteForce.txt
│   ├── TestCaseOutput-DPvsBruteForce.txt 
│   ├── TestCaseResult-DP-LargeDataSet.txt
│   ├── TestCaseResult-DP-MidSizeDataSet.txt
│   ├── TestCaseResult-DP-SmallDataSet.txt
├── README/
│   ├── readme.txt


Prerequisites:

	- Java SE Development Kit 23 or later
	- Eclipse IDE (or any Java-compatible IDE)
	- No external libraries required


Input File Format:

	Each line in the input file should be in the following format:

    	S1 = ACCGGTCGACTGCGCGGAAGCCGGCCGAA
    	S2 = GTCGTTCGGAATGCCGTTGCTCTGTAAA
    	S3 = ATTGCATTGCATGGGCGCGATGCATTTGGTTAATTCCTCG
    	S4 = CTTGCTTAAATGTGCA

	- Lines must include the sequence name and an "=" sign.
	- Only the sequence (right of =) is extracted for processing.
	- You may add more lines (e.g., S5 = ...) for testing.


How to Run the Program:

	You must provide the input file name as a command-line argument.

	From the terminal:

    		java lcsassignment.Main input/DynamicLab2Input.txt

	From Eclipse:

		1. Right-click the project → Run As → Run Configurations
		2. Under "Arguments" tab → Program Arguments:
      			For Example: input/DynamicLab2Input.txt
		3. Click "Apply" → "Run"


Brute Force Notes:
	- Brute force is disabled for sequences longer than 12 characters to avoid memory issues.
	- You can enable or disable it using the `runBruteForce` flag inside `main.java`.


Sample Output (Console):
-------------------------------------------------
Comparing S1 and S2
[Dynamic Programming Approach]
LCS: GGTCGA
Length: 6
Time Taken: 0.5913 ms
Comparisons: 134
[Brute Force Approach]
LCS: CGTCGA
Length: 6
Time Taken: 28.0502 ms
Comparisons: 21498
-------------------------------------------------
...and so on for each pair.

Notes:
	- Output includes labels, stats, and white space for readability.
	- Output files are saved under the `output/` folder.
	- No screenshots included as per assignment policy.
	-If there are any issues with compiling or running the project, please contact:	agrove11@jh.edu


Author: Aastha Grover