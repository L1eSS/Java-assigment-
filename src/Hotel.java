public class Hotel {
    private HotelRoom[] rooms;
    private int count;

    public Hotel(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.rooms = new HotelRoom[capacity];
        this.count = 0;
    }

    public boolean add(HotelRoom room) {
        if (room == null) {
            throw new IllegalArgumentException("Room cannot be null");
        }
        if (count >= rooms.length) {
            return false; // массив полон
        }
        rooms[count] = room;
        count++;
        return true;
    }

    public boolean removeById(int id) {
        for (int i = 0; i < count; i++) {
            if (rooms[i].getId() == id) {
                for (int j = i; j < count - 1; j++) {
                    rooms[j] = rooms[j + 1];
                }
                rooms[count - 1] = null;
                count--;
                return true;
            }
        }
        return false; // не нашли
    }

    public HotelRoom findById(int id) {
        for (int i = 0; i < count; i++) {
            if (rooms[i].getId() == id) {
                return rooms[i];
            }
        }
        return null;
    }

    public double averagePrice() {
        if (count == 0) {
            return 0.0; // массив пуст
        }
        double sum = 0;
        for (int i = 0; i < count; i++) {
            sum += rooms[i].getPricePerNight();
        }
        return sum / count;
    }

    public int countAvailableRooms() {
        int availableCount = 0;
        for (int i = 0; i < count; i++) {
            if (rooms[i].isAvailable()) {
                availableCount++;
            }
        }
        return availableCount;
    }

    public int getCount() {
        return count;
    }

    public void printAll() {
        if (count == 0) {
            System.out.println("Hotel is empty.");
            return;
        }
        for (int i = 0; i < count; i++) {
            System.out.println(rooms[i]);
        }
    }
}