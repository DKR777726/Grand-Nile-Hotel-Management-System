package javaapplication1;

import java.util.ArrayList;

public class Hotel {

    private String hotelName;
    private ArrayList<Room> rooms;
    private ArrayList<Booking> bookings;
    private ArrayList<Staff> staffMembers;
    private ArrayList<Rating> ratings;

    // Constructor
    public Hotel(String hotelName) {

        this.hotelName = hotelName;

        rooms = new ArrayList<>();
        bookings = new ArrayList<>();
        staffMembers = new ArrayList<>();
        ratings = new ArrayList<>();
    }

    // ================= GETTERS & SETTERS =================

    public String getHotelName() {

        return hotelName;
    }

    public void setHotelName(String hotelName) {

        if (hotelName != null && !hotelName.isEmpty())
            this.hotelName = hotelName;
        else
            throw new IllegalArgumentException("Invalid Hotel Name");
    }

    public ArrayList<Room> getRooms() {

        return rooms;
    }

    public ArrayList<Booking> getBookings() {

        return bookings;
    }

    // =====================================================
    // ================== OVERLOADING ======================
    // =====================================================

    // Method 1
    public void addRoom(Room room) {

        if (room != null) {

            rooms.add(room);

        } else {

            throw new IllegalArgumentException("Room cannot be null");
        }
    }

    // Method 2 (OVERLOADING)
    public void addRoom(int roomNumber,
            String roomType,
            String status,
            double price) {

        Room room = new SingleRoom(
                roomNumber,
                roomType,
                status,
                price
        );

        rooms.add(room);
    }

    // =====================================================

    public void addBooking(Booking booking) {

        if (booking != null) {

            bookings.add(booking);

        } else {

            throw new IllegalArgumentException("Booking cannot be null");
        }
    }

    public void addStaff(Staff staff) {

        if (staff != null) {

            staffMembers.add(staff);
        }
    }

    public void addRating(Rating rating) {

        if (rating != null) {

            ratings.add(rating);
        }
    }

    // ================= SEARCH =================

    public Room searchRoom(int roomNumber) {

        for (Room room : rooms) {

            if (room.getRoomNumber() == roomNumber) {

                return room;
            }
        }

        return null;
    }

    // ================= DELETE =================

    public void deleteRoom(int roomNumber) {

        Room room = searchRoom(roomNumber);

        if (room != null) {

            rooms.remove(room);

            System.out.println("Room Deleted Successfully");

        } else {

            System.out.println("Room Not Found");
        }
    }

    // ================= DISPLAY =================

    public void displayRooms() {

        for (Room room : rooms) {

            room.display_Details_of_Room();

            System.out.println("----------------------");
        }
    }

    public double calculateAverageRating() {

        if (ratings.isEmpty())
            return 0;

        double sum = 0;

        for (Rating rating : ratings) {

            sum += rating.getRateNumber();
        }

        return sum / ratings.size();
    }

    public void displayHotelDetails() {

        System.out.println("Hotel Name: " + hotelName);

        System.out.println("Average Rating: "
                + calculateAverageRating());

        displayRooms();
    }
}