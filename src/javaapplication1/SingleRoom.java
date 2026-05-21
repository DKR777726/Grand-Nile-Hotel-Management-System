package javaapplication1;

public class SingleRoom extends Room {

    private boolean hasWifi;

    // Constructor 1
    public SingleRoom(int roomNumber,
            String roomType,
            String status,
            double price ) {

        super(roomNumber, roomType, status, price);

        this.hasWifi = true;
    }

    // Constructor 2 (OVERLOADING)
    public SingleRoom(int roomNumber,
            String roomType,
            String status,
            double price,
            boolean hasWifi) {

        super(roomNumber, roomType, status, price);

        this.hasWifi = hasWifi;
    }

    // Getter
    public boolean isHasWifi() {

        return hasWifi;
    }

    // Setter
    public void setHasWifi(boolean hasWifi) {

        this.hasWifi = hasWifi;
    }

    // Overriding
    @Override
    public double calculatePrice() {

        return getPrice();
    }

    // Display Method
    @Override
    public void display_Details_of_Room() {

        super.display_Details_of_Room();

        System.out.println("Wifi : " + hasWifi);
    }
}