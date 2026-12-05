
package TDD;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/*
 * UC1: Test fare calculation for a single ride.
 * UC2: Test aggregate fare for multiple rides.
 * UC3: Test enhanced invoice generation.
 * UC4: Test invoice service using user ID.
 * UC5: Test premium ride fare calculation.
 */

public class InvoiceGeneratorTest {

    // UC1: Test normal fare calculation
    @Test
    public void givenDistanceAndTime_ShouldReturnTotalFare() {

        Ride ride = new Ride(2.0, 5);
        InvoiceGenerator invoiceGenerator = new InvoiceGenerator();

        double fare = invoiceGenerator.calculateFare(ride);

        assertEquals(25.0, fare, 0.001);
    }

    // UC1: Test minimum fare calculation
    @Test
    public void givenDistanceAndTimeBelowMinimum_ShouldReturnMinimumFare() {

        Ride ride = new Ride(0.2, 1);
        InvoiceGenerator invoiceGenerator = new InvoiceGenerator();

        double fare = invoiceGenerator.calculateFare(ride);

        assertEquals(5.0, fare, 0.001);
    }

    // UC2: Test aggregate fare for multiple rides
    @Test
    public void givenMultipleRides_ShouldReturnTotalFare() {

        Ride[] rides = {
                new Ride(2.0, 5),
                new Ride(0.2, 1),
                new Ride(5.0, 10)
        };

        InvoiceGenerator invoiceGenerator = new InvoiceGenerator();

        double totalFare = invoiceGenerator.calculateFare(rides);

        assertEquals(90.0, totalFare, 0.001);
    }

    // UC3: Test enhanced invoice generation
    @Test
    public void givenMultipleRides_ShouldReturnEnhancedInvoice() {

        Ride[] rides = {
                new Ride(2.0, 5),
                new Ride(0.2, 1),
                new Ride(5.0, 10)
        };

        InvoiceGenerator invoiceGenerator = new InvoiceGenerator();

        Invoice invoice = invoiceGenerator.calculateInvoice(rides);

        assertEquals(3, invoice.getNumberOfRides());
        assertEquals(90.0, invoice.getTotalFare(), 0.001);
        assertEquals(30.0, invoice.getAverageFare(), 0.001);
    }

    // UC4: Test invoice generation using user ID
    @Test
    public void givenUserId_ShouldReturnInvoiceForUserRides() {

        RideRepository rideRepository = new RideRepository();
        InvoiceGenerator invoiceGenerator = new InvoiceGenerator();

        rideRepository.addRide("USER1", new Ride(2.0, 5));
        rideRepository.addRide("USER1", new Ride(5.0, 10));
        rideRepository.addRide("USER2", new Ride(1.0, 2));

        InvoiceService invoiceService =
                new InvoiceService(rideRepository, invoiceGenerator);

        Invoice invoice = invoiceService.generateInvoice("USER1");

        assertEquals(2, invoice.getNumberOfRides());
        assertEquals(85.0, invoice.getTotalFare(), 0.001);
        assertEquals(42.5, invoice.getAverageFare(), 0.001);
    }

    // UC5: Test premium ride fare calculation
    @Test
    public void givenPremiumRide_ShouldReturnPremiumFare() {

        Ride ride = new Ride(2.0, 5, true);
        InvoiceGenerator invoiceGenerator = new InvoiceGenerator();

        double fare = invoiceGenerator.calculateFare(ride);

        assertEquals(40.0, fare, 0.001);
    }

    // UC5: Test minimum fare for premium ride
    @Test
    public void givenPremiumRideBelowMinimum_ShouldReturnMinimumFare() {

        Ride ride = new Ride(0.2, 1, true);
        InvoiceGenerator invoiceGenerator = new InvoiceGenerator();

        double fare = invoiceGenerator.calculateFare(ride);

        assertEquals(20.0, fare, 0.001);
    }
}
