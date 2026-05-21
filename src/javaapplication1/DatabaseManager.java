package javaapplication1;

import java.sql.*;

public class DatabaseManager {

    Connection connection;

    public DatabaseManager() {

        try {

            Class.forName("org.sqlite.JDBC");

            connection =
                    DriverManager.getConnection(
                            "jdbc:sqlite:hotel.db");

            System.out.println(
                    "SQLite Connected Successfully");

        } catch (Exception e) {

            System.out.println("Database connection error: " + e.getMessage());
            e.printStackTrace();
        }
    }

   

    public void createTables() {

        try {

          
            Statement stmt = connection.createStatement();
            stmt.execute("DROP TABLE IF EXISTS bookings");

            String query =
                    "CREATE TABLE IF NOT EXISTS bookings ("
                            + "id               INTEGER PRIMARY KEY AUTOINCREMENT,"
                            + "guest_name       TEXT,"
                            + "email            TEXT,"
                            + "phone            TEXT,"
                            + "age              INTEGER,"
                            + "national_id      TEXT,"
                            + "address          TEXT,"
                            + "religion         TEXT,"
                            + "gender           TEXT,"
                            + "marital_status   TEXT,"
                            + "room_number      INTEGER,"
                            + "room_type        TEXT,"
                            + "room_status      TEXT,"
                            + "price_per_night  REAL,"
                            + "wifi_code        TEXT,"
                            + "num_beds         INTEGER,"
                            + "view_type        TEXT,"
                            + "nights           INTEGER,"
                            + "check_in         TEXT,"
                            + "check_out        TEXT,"
                            + "employee_id      INTEGER,"
                            + "salary           REAL,"
                            + "role             TEXT,"
                            + "shift            TEXT,"
                            + "hire_date        TEXT,"
                            + "rate_number      INTEGER,"
                            + "comment          TEXT,"
                            + "meal_type        TEXT,"
                            + "num_meals        INTEGER,"
                            + "food_base_price  REAL,"
                            + "has_food_service INTEGER,"
                            + "has_laundry      INTEGER,"
                            + "payment_method   TEXT,"
                            + "total_price      REAL"
                            + ")";

            stmt.execute(query);

            System.out.println("Table Created Successfully");

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }


    public void insertBooking(
            String guestName,   String email,       String phone,
            int    age,         String nationalId,  String address,
            String religion,    String gender,      String maritalStatus,
            int    roomNumber,  String roomType,    String roomStatus,
            double pricePerNight, String wifiCode,
            int    numBeds,     String viewType,
            int    nights,      String checkIn,     String checkOut,
            int    employeeId,  double salary,      String role,
            String shift,       String hireDate,
            int    rateNumber,  String comment,
            String mealType,    int numMeals,       double foodBasePrice,
            boolean hasFoodService, boolean hasLaundry,
            String paymentMethod,   double totalPrice) {

        try {

            String query =
                    "INSERT INTO bookings ("
                    + "guest_name, email, phone, age, national_id, address, religion, gender, marital_status,"
                    + "room_number, room_type, room_status, price_per_night, wifi_code, num_beds, view_type,"
                    + "nights, check_in, check_out,"
                    + "employee_id, salary, role, shift, hire_date,"
                    + "rate_number, comment,"
                    + "meal_type, num_meals, food_base_price,"
                    + "has_food_service, has_laundry, payment_method, total_price"
                    + ") VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

            PreparedStatement ps = connection.prepareStatement(query);

            ps.setString (1,  guestName);
            ps.setString (2,  email);
            ps.setString (3,  phone);
            ps.setInt    (4,  age);
            ps.setString (5,  nationalId);
            ps.setString (6,  address);
            ps.setString (7,  religion);
            ps.setString (8,  gender);
            ps.setString (9,  maritalStatus);
            ps.setInt    (10, roomNumber);
            ps.setString (11, roomType);
            ps.setString (12, roomStatus);
            ps.setDouble (13, pricePerNight);
            ps.setString (14, wifiCode);
            ps.setInt    (15, numBeds);
            ps.setString (16, viewType);
            ps.setInt    (17, nights);
            ps.setString (18, checkIn);
            ps.setString (19, checkOut);
            ps.setInt    (20, employeeId);
            ps.setDouble (21, salary);
            ps.setString (22, role);
            ps.setString (23, shift);
            ps.setString (24, hireDate);
            ps.setInt    (25, rateNumber);
            ps.setString (26, comment);
            ps.setString (27, mealType);
            ps.setInt    (28, numMeals);
            ps.setDouble (29, foodBasePrice);
            ps.setBoolean(30, hasFoodService);
            ps.setBoolean(31, hasLaundry);
            ps.setString (32, paymentMethod);
            ps.setDouble (33, totalPrice);

            ps.executeUpdate();

            System.out.println("Booking Saved Successfully");

        } catch (Exception e) {

            System.out.println(
                    e.getMessage());
        }
    }
}