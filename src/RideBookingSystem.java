import java.util.ArrayList;
import java.util.List;

public class RideBookingSystem {
    //1. lists having data
    private List<Ride> rideList = new ArrayList<>();
    private List<User> userList = new ArrayList<>();

    // 2. Register a new user
    public void registerUser(User user) {
        userList.add(user);
        System.out.println("User " + user.getName() + " registered successfully!");
    }

    // 3. Login logic
    public User userLogin(String email, String pwd) {
        for (User user : userList) {
            if (user.getEmail().equals(email) && user.getPwd().equals(pwd)) {
                return user; // Login successful
            }
        }
        return null; // Login failed
    }

    // 4. Create a ride (Added User creator parameter)
    public void createRide(User creator, String source, String destination, int total_seats, double fare) {
        // Initial available seats = total seats
        Ride ride = new Ride(source, destination, total_seats, total_seats, fare);
        ride.setCreatedBy(creator); // we need a setter in Ride.java or allow direct access
        rideList.add(ride);
        System.out.println("Ride created successfully!");
    }

    public List<Ride> getRideList() {
        return rideList;
    }

    // 5. Search for rides
    public List<Ride> searchRide(String source, String destination) {
        List<Ride> result = new ArrayList<>();
        for (Ride ride : rideList) {
            if (ride.source.equalsIgnoreCase(source) && ride.destination.equalsIgnoreCase(destination)) {
                result.add(ride);
            }
        }
        return result;
    }

    // 6. Book a ride
    public boolean bookRide(Ride ride, int seatsToBook) {
        if (ride.available_seats >= seatsToBook) {
            ride.available_seats -= seatsToBook;
            System.out.println("Booking successful! Seats remaining: " + ride.available_seats);
            return true;
        } else {
            System.out.println("Booking failed. Not enough seats.");
            return false;
        }
    }
}