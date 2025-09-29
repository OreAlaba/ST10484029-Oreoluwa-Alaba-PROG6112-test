package staduim;

// Abstract class that implements the interface
public abstract class Cricket implements ICricket {
    // Variables to hold batsman details
    private String batsmanName;
    private String stadiumName;
    private int runsScored;

    // Constructor that accepts batsman's name, stadium, and runs
    public Cricket(String batsmanName, String stadiumName, int runsScored) {
        this.batsmanName = batsmanName;
        this.stadiumName = stadiumName;
        this.runsScored = runsScored;
    }

    // Getters (implementing methods from the interface)
    @Override
    public String getBatsman() {
        return batsmanName;
    }

    @Override
    public String getStadium() {
        return stadiumName;
    }

    @Override
    public int getRunsScored() {
        return runsScored;
    }

    // Abstract method to be implemented by subclasses
    public abstract void printReport();
}

