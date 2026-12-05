
package TDD;

/*
 * UC1: Represents a cab ride with distance and duration.
 * UC5: Identifies whether the ride is normal or premium.
 */

public class Ride {

    private final double distance;
    private final int time;
    private final boolean premium;

    // Constructor for a normal ride
    public Ride(double distance, int time) {
        this(distance, time, false);
    }

    // UC5: Constructor for normal or premium ride
    public Ride(double distance, int time, boolean premium) {
        this.distance = distance;
        this.time = time;
        this.premium = premium;
    }

    public double getDistance() {
        return distance;
    }

    public int getTime() {
        return time;
    }

    public boolean isPremium() {
        return premium;
    }
}
