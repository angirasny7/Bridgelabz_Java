
package TDD;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
 * UC4: Ride Repository
 * Stores rides for different users and retrieves rides using user ID.
 */

public class RideRepository {

    private final Map<String, List<Ride>> userRides = new HashMap<>();

    // Add a ride for a particular user
    public void addRide(String userId, Ride ride) {

        userRides.putIfAbsent(userId, new ArrayList<>());

        userRides.get(userId).add(ride);
    }

    // Retrieve all rides for a particular user
    public List<Ride> getRides(String userId) {

        return new ArrayList<>(
                userRides.getOrDefault(userId, new ArrayList<>())
        );
    }
}
