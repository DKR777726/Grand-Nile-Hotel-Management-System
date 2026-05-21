package javaapplication1;

public abstract class Room {

    private int roomNumber;
    private String roomType;
    private String status;
    private double price;

    // Default Constructor
    public Room() {

        this.roomNumber = 0;
        this.roomType = "Unknown";
        this.status = "Available";
        this.price = 0;
    }

    // Constructor 1
    public Room(int roomNumber, String roomType,
            String status, double price) {

        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.status = status;
        this.price = price;
    }

    // Getter
    public int getRoomNumber() {

        return roomNumber;
    }

    // Setter
    public void setRoomNumber(int roomNumber) {

        if (roomNumber > 0)
            this.roomNumber = roomNumber;
        else
            throw new IllegalArgumentException("Invalid Room Number");
    }

    // Getter
    public String getRoomType() {

        return roomType;
    }

    // Setter
    public void setRoomType(String roomType) {

        if (roomType != null && !roomType.isEmpty())
            this.roomType = roomType;
        else
            throw new IllegalArgumentException("Invalid Room Type");
    }

    // Getter
    public String getStatus() {

        return status;
    }

    // Setter
    public void setStatus(String status) {

        if (status != null && !status.isEmpty())
            this.status = status;
        else
            throw new IllegalArgumentException("Invalid Status");
    }

    // Getter
    public double getPrice() {

        return price;
    }

    // Setter
    public void setPrice(double price) {

        if (price > 0)
            this.price = price;
        else
            throw new IllegalArgumentException("Invalid Price");
    }

    // Abstract Method
    public abstract double calculatePrice();

    // Display Method
    public void display_Details_of_Room() {

        System.out.println("Room Number : " + roomNumber);
        System.out.println("Room Type : " + roomType);
        System.out.println("Status : " + status);
        System.out.println("Price : " + price);
    }
}