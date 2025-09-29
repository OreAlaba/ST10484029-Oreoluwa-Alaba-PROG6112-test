package staduim;

import java.util.Scanner;

public class RunApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ask for user input
        System.out.print("The cricketer name: ");
        String batsman = scanner.nextLine();

        System.out.print("Enter the stadium: ");
        String stadium = scanner.nextLine();

        System.out.print("Enter the total runs scored by " + batsman + " at " + stadium + ": ");
        int runs = scanner.nextInt();

        // Create an object of CricketRunScored
        CricketRunScored record = new CricketRunScored(batsman, stadium, runs);

        // Print the report
        record.printReport();
    }
}

