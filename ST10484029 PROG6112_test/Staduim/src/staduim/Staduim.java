package staduim;

import java.util.Scanner;

public class Staduim {

    public static void main(String[] args) {
        
        System.out.println("--------------------------------------------------------------------------------------");
        
        Scanner scanner = new Scanner(System.in); // Scanner is used to read input from the user

        // Arrays to store the names of stadiums and batsmen
        String[] stadiums = {"KINGSMEAD", "St Georges", "WANDERERS"};
        String[] batsmen = {"Jacques Kallis", "Hasham Amla", "Ab de Villier"};

        // 2D Array to store runs (rows = stadiums, columns = batsmen)
        // runs[i][j] means runs scored at stadium i by batsman j
        int[][] runs = new int[stadiums.length][batsmen.length];

        // Input runs for each batsman at each stadium
        for (int i = 0; i < stadiums.length; i++) { // loop through stadiums
            System.out.println("\nEnter runs scored at " + stadiums[i] + ":");
            for (int j = 0; j < batsmen.length; j++) { // loop through batsmen
                System.out.print(batsmen[j] + ": ");
                runs[i][j] = scanner.nextInt(); // store the runs entered into the array
            }
        }

        // Display runs scored report (narrative style like in your screenshot)
        System.out.println("\nRuns scored report");
        System.out.println("--------------------------------------------------");

        for (int j = 0; j < batsmen.length; j++) { // loop through batsmen
            for (int i = 0; i < stadiums.length; i++) { // loop through stadiums
                // Print runs scored by a batsman at a specific stadium
                System.out.println(batsmen[j] + " runs at " + stadiums[i] + ": " + runs[i][j]);
            }
            System.out.println(); // blank line between batsmen for readability
        }

        // Calculate and display total runs scored at each stadium (all batsmen combined)
        System.out.println("--------------------------------------------------------------------------------------");
        System.out.println("Total Runs at Stadium:");
        System.out.println("--------------------------------------------------------------------------------------");
        int maxIndex = 0; // keep track of the stadium with the most runs
        int[] totalByStadium = new int[stadiums.length]; // array to store stadium totals

        for (int i = 0; i < stadiums.length; i++) { // loop through stadiums
            for (int j = 0; j < batsmen.length; j++) { // loop through batsmen
                totalByStadium[i] += runs[i][j]; // add runs from each batsman at this stadium
            }
            // Print total runs at this stadium
            System.out.println(stadiums[i] + ": " + totalByStadium[i]);

            // Check if this stadium has the most runs
            if (totalByStadium[i] > totalByStadium[maxIndex]) {
                maxIndex = i; // update the index of stadium with highest total
            }
        }

        // Display the stadium with the highest total runs
        System.out.println("--------------------------------------------------------------------------------------");
        System.out.println("\nStadium with most runs: " + stadiums[maxIndex] + " (" + totalByStadium[maxIndex] + ")");
        System.out.println("--------------------------------------------------------------------------------------");
    }
}
