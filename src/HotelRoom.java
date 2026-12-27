public class HotelRoom {
    private static int nextId = 1;

    private final int id;
    private String roomType;
    private double pricePerNight;
    private boolean available;

    public HotelRoom(String roomType, double pricePerNight) {
        this.id = nextId++;
        setRoomType(roomType);
        setPricePerNight(pricePerNight);
        this.available = true;
    }

    public HotelRoom(String roomType) {
        this(roomType, 100.0);
    }

    public int getId() {
        return id;
    }

    public String getRoomType() {
        return roomType;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setRoomType(String roomType) {
        if (roomType == null || roomType.trim().isEmpty()) {
            throw new IllegalArgumentException("Room type cannot be empty");
        }
        this.roomType = roomType.trim();
    }

    public void setPricePerNight(double pricePerNight) {
        if (pricePerNight <= 0) {
            throw new IllegalArgumentException("Price must be positive");
        }
        this.pricePerNight = pricePerNight;
    }

    public boolean book() {
        if (!available) {
            return false;
        }
        available = false;
        return true;
    }

    public boolean checkOut() {
        if (available) {
            return false;
        }
        available = true;
        return true;
    }

    public void applyDiscount(double percent) {
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("Discount must be between 0 and 100");
        }
        this.pricePerNight = this.pricePerNight * (1.0 - percent / 100.0);
    }

    @Override
    public String toString() {
        return "HotelRoom{id=" + id
                + ", type='" + roomType + '\''
                + ", price=" + String.format("%.2f", pricePerNight)
                + ", available=" + available + '}';
    }
}
