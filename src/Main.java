public class Main {
    public static void main(String[] args) {
        Hotel hotel = new Hotel(5);

        HotelRoom r1 = new HotelRoom("Single", 120.0);
        HotelRoom r2 = new HotelRoom("Double"); // цена 100.0 по умолчанию
        HotelRoom r3 = new HotelRoom("Suite", 300.0);

        hotel.add(r1);
        hotel.add(r2);
        hotel.add(r3);

        System.out.println("=== All rooms ===");
        hotel.printAll();

        System.out.println("\nBooking room " + r1.getId() + ": " + r1.book());
        System.out.println("Booking room " + r1.getId() + " again: " + r1.book());
        System.out.println("Available rooms: " + hotel.countAvailableRooms());

        r3.applyDiscount(20);
        System.out.println("After 20% discount on Suite: " + r3);
        System.out.println("Average price: " + String.format("%.2f", hotel.averagePrice()));

        System.out.println("\nFind room 2: " + hotel.findById(2));
        System.out.println("Remove room 2: " + hotel.removeById(2));
        System.out.println("\n=== After removal ===");
        hotel.printAll();

        try {
            new HotelRoom("BadRoom", -50);
        } catch (IllegalArgumentException e) {
            System.out.println("\nRejected invalid room: " + e.getMessage());
        }
    }
}