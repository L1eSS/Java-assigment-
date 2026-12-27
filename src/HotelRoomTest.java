public class HotelRoomTest {
    public static void main(String[] args) {
        HotelRoom r = new HotelRoom("Deluxe", 200.0);
        check("normal: price saved", r.getPricePerNight() == 200.0);

        check("normal: book works", r.book());
        check("normal: checkout works", r.checkOut());

        r.applyDiscount(10);
        check("normal: 10% discount", Math.abs(r.getPricePerNight() - 180.0) < 0.001);

        r.applyDiscount(0);
        check("boundary: 0% discount keeps price", Math.abs(r.getPricePerNight() - 180.0) < 0.001);

        Hotel emptyHotel = new Hotel(2);
        check("boundary: empty hotel average is 0", emptyHotel.averagePrice() == 0.0);

        emptyHotel.add(new HotelRoom("A", 50));
        emptyHotel.add(new HotelRoom("B", 60));
        check("boundary: full hotel rejects 3rd room", !emptyHotel.add(new HotelRoom("C", 70)));

        try {
            new HotelRoom("Invalid", -10);
            check("invalid: negative price rejected", false);
        } catch (IllegalArgumentException e) {
            check("invalid: negative price rejected", true);
        }

        try {
            new HotelRoom("   ", 100);
            check("invalid: empty room type rejected", false);
        } catch (IllegalArgumentException e) {
            check("invalid: empty room type rejected", true);
        }
    }

    static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS: " : "FAIL: ") + name);
    }
}