package staduim;

// Subclass that extends the abstract class Cricket
public class CricketRunScored extends Cricket {

    // Constructor passes values to parent class
    public CricketRunScored(String batsmanName, String stadiumName, int runsScored) {
        super(batsmanName, stadiumName, runsScored);
    }

    // Implementation of printReport method
    @Override
    public void printReport() {
        
        System.out.println("\nBatsman runs scored report");
        System.out.println("************************************");
        System.out.println("Cricket Player: " + getBatsman());
        System.out.println("Stadium: " + getStadium());
        System.out.println("Total Runs scored: " + getRunsScored());
    }
}

