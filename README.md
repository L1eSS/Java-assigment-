Hotel Management System (IT-2609 — Assignment 1)

A simple Java console application demonstrating Object-Oriented Programming concepts: encapsulation, constructors chaining (this(...)), static ID generation, input validation with exceptions, array-based container management, and automated unit checks.

Variant: 1 (HotelRoom / Hotel)

Student: Albert Potoku (ID: 260271)

Project Structure

.
├── .gitignore
├── README.md
└── src/
├── Hotel.java          # Container class managing an array of HotelRoom objects
├── HotelRoom.java      # Main entity class with validation and behavior methods
├── HotelRoomTest.java  # Automated test suite (9 normal/boundary/invalid checks)
└── Main.java           # Demonstration program without user input


Features

HotelRoom (Main Entity)

Unique ID generation: Automatically assigns sequential IDs using a static counter (nextId).

Constructor chaining: Overloaded constructor HotelRoom(String roomType) calls this(roomType, 100.0).

Validation: Rejects empty/blank room types, non-positive prices, and discount percentages outside 0–100 by throwing IllegalArgumentException.

Behavior methods:

book() — books the room if available.

checkOut() — frees the room if currently occupied.

applyDiscount(double percent) — reduces the nightly price by a percentage.

Formatting: Overridden toString() for clear console output.

Hotel (Container Class)

Stores rooms in a fixed-size array (HotelRoom[]) and handles both empty and full states safely.

add(HotelRoom room) — adds a room (rejects null, returns false if full).

removeById(int id) — removes a room and shifts array elements left.

findById(int id) — searches for a room by ID.

averagePrice() — calculates average room price (0.0 when empty).

countAvailableRooms() — counts currently available rooms.

printAll() — prints all rooms or "Hotel is empty.".

How to Compile and Run

Open a terminal in the project root directory and run the following commands:

1. Compile all source files

javac -d out src/*.java


2. Run the main demonstration

java -cp out Main


3. Run the automated tests

java -cp out HotelRoomTest


Note: Compiled .class files and the out/ directory are excluded from Git via .gitignore.