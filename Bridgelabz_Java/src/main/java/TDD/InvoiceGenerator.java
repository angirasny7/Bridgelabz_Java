
package TDD;

/*
 * UC1: Calculate fare for a single cab ride.
 * UC2: Calculate aggregate fare for multiple rides.
 * UC3: Generate enhanced invoice.
 * UC5: Calculate fare for normal and premium rides.
 */

public class InvoiceGenerator {

    // Normal ride fare details
    private static final double NORMAL_COST_PER_KM = 10.0;
    private static final double NORMAL_COST_PER_MINUTE = 1.0;
    private static final double NORMAL_MINIMUM_FARE = 5.0;

    // Premium ride fare details
    private static final double PREMIUM_COST_PER_KM = 15.0;
    private static final double PREMIUM_COST_PER_MINUTE = 2.0;
    private static final double PREMIUM_MINIMUM_FARE = 20.0;

    // UC1 and UC5: Calculate fare for a single ride
    public double calculateFare(Ride ride) {

        double costPerKm;
        double costPerMinute;
        double minimumFare;

        if (ride.isPremium()) {
            costPerKm = PREMIUM_COST_PER_KM;
            costPerMinute = PREMIUM_COST_PER_MINUTE;
            minimumFare = PREMIUM_MINIMUM_FARE;
        } else {
            costPerKm = NORMAL_COST_PER_KM;
            costPerMinute = NORMAL_COST_PER_MINUTE;
            minimumFare = NORMAL_MINIMUM_FARE;
        }

        double totalFare =
                ride.getDistance() * costPerKm
                        + ride.getTime() * costPerMinute;

        return Math.max(totalFare, minimumFare);
    }

    // UC2: Calculate aggregate fare for multiple rides
    public double calculateFare(Ride[] rides) {

        double totalFare = 0;

        for (Ride ride : rides) {
            totalFare += calculateFare(ride);
        }

        return totalFare;
    }

    // UC3: Generate enhanced invoice
    public Invoice calculateInvoice(Ride[] rides) {

        double totalFare = calculateFare(rides);

        return new Invoice(rides.length, totalFare);
    }
}
