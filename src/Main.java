import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        RideBookingSystem system = new RideBookingSystem();
        Scanner sc = new Scanner(System.in);
        User currentUser = null; // Tracks the currently logged-in user

        while (true) {
            System.out.println("\n--- Cab Booking System ---");
            if (currentUser != null) {
                System.out.println("Logged in as: " + currentUser.getName());
            }
            System.out.println("1. Register User");
            System.out.println("2. Login");
            System.out.println("3. Create Ride");
            System.out.println("4. View All Rides");
            System.out.println("5. Search Ride");
            System.out.println("6. Book Ride");
            System.out.println("7. Logout");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // Consume newline left-over

            switch (choice) {
                case 1: // Register
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();
                    System.out.print("Enter Mobile: ");
                    long mobile = sc.nextLong();
                    sc.nextLine(); // consume newline
                    System.out.print("Enter Password: ");
                    String pwd = sc.nextLine();

                    User newUser = new User();
                    newUser.setName(name);
                    newUser.setEmail(email);
                    newUser.setMobile(mobile);
                    newUser.setPwd(pwd);
                    system.registerUser(newUser);
                    break;

                case 2: // Login
                    System.out.print("Enter Email: ");
                    String loginEmail = sc.nextLine();
                    System.out.print("Enter Password: ");
                    String loginPwd = sc.nextLine();
                    currentUser = system.userLogin(loginEmail, loginPwd);
                    if (currentUser != null) {
                        System.out.println("Login Successful!");
                    } else {
                        System.out.println("Invalid Credentials.");
                    }
                    break;

                case 3: // Create Ride
                    if (currentUser == null) {
                        System.out.println("Please login first.");
                        break;
                    }
                    System.out.print("Source: ");
                    String src = sc.nextLine();
                    System.out.print("Destination: ");
                    String dest = sc.nextLine();
                    System.out.print("Total Seats: ");
                    int seats = sc.nextInt();
                    System.out.print("Fare: ");
                    double fare = sc.nextDouble();

                    system.createRide(currentUser, src, dest, seats, fare);
                    break;

                case 4: // View All
                    List<Ride> allRides = system.getRideList();
                    for (int i = 0; i < allRides.size(); i++) {
                        System.out.println((i + 1) + ". " + allRides.get(i));
                    }
                    break;

                case 5: // Search
                    System.out.print("Source: ");
                    String s = sc.nextLine();
                    System.out.print("Destination: ");
                    String d = sc.nextLine();
                    List<Ride> found = system.searchRide(s, d);
                    if(found.isEmpty()) System.out.println("No rides found.");
                    else found.forEach(System.out::println);
                    break;

                case 6: // Book Ride
                    if (currentUser == null) {
                        System.out.println("Please login first.");
                        break;
                    }
                    // Simple flow: show all rides, ask user to pick an index
                    List<Ride> rides = system.getRideList();
                    if (rides.isEmpty()) {
                        System.out.println("No rides available to book.");
                        break;
                    }
                    for (int i = 0; i < rides.size(); i++) {
                        System.out.println((i + 1) + ". " + rides.get(i));
                    }
                    System.out.print("Select ride number to book: ");
                    int rideIndex = sc.nextInt() - 1;

                    if (rideIndex >= 0 && rideIndex < rides.size()) {
                        System.out.print("Enter number of seats: ");
                        int seatsToBook = sc.nextInt();
                        system.bookRide(rides.get(rideIndex), seatsToBook);
                    } else {
                        System.out.println("Invalid ride selection.");
                    }
                    break;

                case 7: // Logout
                    currentUser = null;
                    System.out.println("Logged out.");
                    break;

                case 8: // Exit
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}