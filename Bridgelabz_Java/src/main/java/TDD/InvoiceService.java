
package TDD;

import java.util.List;

/*
 * UC4: Invoice Service
 * Retrieves rides for a user from RideRepository
 * and generates an invoice using InvoiceGenerator.
 */

public class InvoiceService {

    private final RideRepository rideRepository;
    private final InvoiceGenerator invoiceGenerator;

    public InvoiceService(
            RideRepository rideRepository,
            InvoiceGenerator invoiceGenerator) {

        this.rideRepository = rideRepository;
        this.invoiceGenerator = invoiceGenerator;
    }

    // Generate invoice for a particular user
    public Invoice generateInvoice(String userId) {

        List<Ride> rides = rideRepository.getRides(userId);

        return invoiceGenerator.calculateInvoice(
                rides.toArray(new Ride[0])
        );
    }
}
