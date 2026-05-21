package javaapplication1;

public class DoubleRoom extends Room {

    private int numberOfBeds;
    private String viewType;

    // Constructor 1
    public DoubleRoom(int numberOfBeds,
            String viewType,
            int roomNumber,
            String roomType,
            String status,
            double price) {

        super(roomNumber, roomType, status, price);

        this.setNumberOfBeds(numberOfBeds);
        this.setViewType(viewType);
    }

    // Constructor 2 (OVERLOADING)
    public DoubleRoom(int numberOfBeds,
            String viewType,
            int roomNumber,
            String roomType,
            String status,
            double price,
            boolean extraService) {

        super(roomNumber, roomType, status, price);

        this.setNumberOfBeds(numberOfBeds);
        this.setViewType(viewType);
    }

    // Getter
    public int getNumberOfBeds() {

        return numberOfBeds;
    }

    // Setter
    public void setNumberOfBeds(int numberOfBeds) {

        if (numberOfBeds > 0)

            this.numberOfBeds = numberOfBeds;

        else

            throw new IllegalArgumentException(
                    "Invalid Number of Beds : it must be positive"
            );
    }

    // Getter
    public String getViewType() {

        return viewType;
    }

    // Setter
    public void setViewType(String viewType) {

        if (viewType != null && !viewType.isEmpty())

            this.viewType = viewType;

        else

            throw new IllegalArgumentException(
                    "Invalid View Type"
            );
    }

    // Overriding
    @Override
    public double calculatePrice() {

        return getPrice() + 300;
    }

    // Display Method
    @Override
    public void display_Details_of_Room() {

        super.display_Details_of_Room();

        System.out.println("Number Of Beds : "
                + numberOfBeds);

        System.out.println("View Type : "
                + viewType);
    }
}