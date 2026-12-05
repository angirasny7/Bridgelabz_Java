
package TDD;

/*
 * UC3: Enhanced Invoice
 * Stores total number of rides, total fare
 * and average fare per ride.
 */

public class Invoice {

    private final int numberOfRides;
    private final double totalFare;
    private final double averageFare;

    public Invoice(int numberOfRides, double totalFare) {
        this.numberOfRides = numberOfRides;
        this.totalFare = totalFare;

        this.averageFare = numberOfRides == 0
                ? 0
                : totalFare / numberOfRides;
    }

    public int getNumberOfRides() {
        return numberOfRides;
    }

    public double getTotalFare() {
        return totalFare;
    }

    public double getAverageFare() {
        return averageFare;
    }

    @Override
    public String toString() {
        return "Invoice Details\n"
                + "Total Rides: " + numberOfRides + "\n"
                + "Total Fare: Rs. " + totalFare + "\n"
                + "Average Fare: Rs. " + averageFare;
    }
}
