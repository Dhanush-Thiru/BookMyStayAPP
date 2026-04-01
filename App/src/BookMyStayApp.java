import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class BookMyStayApp {
    
    // A simple class to represent a Hotel
    static class Hotel {
        String name;
        String location;
        double pricePerNight;

        public Hotel(String name, String location, double pricePerNight) {
            this.name = name;
            this.location = location;
            this.pricePerNight = pricePerNight;
        }

        @Override
        public String toString() {
            return name + " (" + location + ") - $" + pricePerNight + "/night";
        }
    }

    // A simple class to represent a Booking
    static class Booking {
        Hotel hotel;
        String guestName;
        int nights;

        public Booking(Hotel hotel, String guestName, int nights) {
            this.hotel = hotel;
            this.guestName = guestName;
            this.nights = nights;
        }

        @Override
        public String toString() {
            return "Booking for " + guestName + " at " + hotel.name + " for " + nights + " nights. Total: $" + (hotel.pricePerNight * nights);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Hotel> hotels = new ArrayList<>();
        List<Booking> bookings = new ArrayList<>();

        // Add some dummy hotels
        hotels.add(new Hotel("Ocean View Resort", "Miami", 150.0));
        hotels.add(new Hotel("Mountain Retreat", "Denver", 120.0));
        hotels.add(new Hotel("City Center Inn", "New York", 200.0));

        System.out.println("=========================================");
        System.out.println("       Welcome to BookMyStay App!        ");
        System.out.println("=========================================");

        boolean running = true;
        while (running) {
            System.out.println("\nMain Menu:");
            System.out.println("1. View Available Hotels");
            System.out.println("2. Book a Stay");
            System.out.println("3. View My Bookings");
            System.out.println("4. Exit");
            System.out.print("Please select an option (1-4): ");

            String input = scanner.nextLine();

            switch (input) {
                case "1":
                    System.out.println("\n--- Available Hotels ---");
                    for (int i = 0; i < hotels.size(); i++) {
                        System.out.println((i + 1) + ". " + hotels.get(i));
                    }
                    break;

                case "2":
                    System.out.println("\n--- Book a Stay ---");
                    System.out.println("Available Hotels:");
                    for (int i = 0; i < hotels.size(); i++) {
                        System.out.println((i + 1) + ". " + hotels.get(i));
                    }
                    System.out.print("Enter the number of the hotel you want to book: ");
                    try {
                        int hotelChoice = Integer.parseInt(scanner.nextLine());
                        if (hotelChoice > 0 && hotelChoice <= hotels.size()) {
                            Hotel selectedHotel = hotels.get(hotelChoice - 1);
                            
                            System.out.print("Enter your name: ");
                            String guestName = scanner.nextLine();
                            
                            System.out.print("Enter number of nights: ");
                            int nights = Integer.parseInt(scanner.nextLine());
                            
                            if (nights > 0) {
                                Booking newBooking = new Booking(selectedHotel, guestName, nights);
                                bookings.add(newBooking);
                                System.out.println("Success! Your booking has been confirmed.");
                                System.out.println("Details: " + newBooking);
                            } else {
                                System.out.println("Invalid number of nights.");
                            }
                        } else {
                            System.out.println("Invalid hotel selection.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input. Please enter numbers only.");
                    }
                    break;

                case "3":
                    System.out.println("\n--- My Bookings ---");
                    if (bookings.isEmpty()) {
                        System.out.println("No bookings found.");
                    } else {
                        for (int i = 0; i < bookings.size(); i++) {
                            System.out.println((i + 1) + ". " + bookings.get(i));
                        }
                    }
                    break;

                case "4":
                    System.out.println("Thank you for using BookMyStay! Goodbye.");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        
        scanner.close();
    }
}
