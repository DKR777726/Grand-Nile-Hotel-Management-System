package javaapplication1;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.*;
import java.awt.*;
import java.awt.event.*;

public class HotelGUI extends JFrame {

    // ===== GUEST =====
    JTextField guestNameField;
    JTextField emailField;
    JTextField phoneField;
    JTextField ageField;
    JTextField nationalIdField;
    JTextField addressField;
    JComboBox<String> religionBox;
    JComboBox<String> genderBox;
    JComboBox<String> maritalStatusBox;

    // ===== ROOM =====
    JTextField roomNumberField;
    JTextField nightsField;
    JTextField checkInField;
    JTextField checkOutField;
    JComboBox<String> roomTypeBox;
    JComboBox<String> roomStatusBox;
    JTextField roomPriceField;         // auto-calculated, non-editable
    JLabel wifiInfoLabel;              // replaces hasWifiCheck
    JComboBox<Integer> numberOfBedsBox;
    JComboBox<String> viewTypeBox;

    // ===== STAFF =====
    JComboBox<String> staffNameBox;
    JComboBox<String> salaryBox;
    JComboBox<String> roleBox;
    JComboBox<String> shiftBox;
    JComboBox<String> hireDayBox;
    JComboBox<String> hireMonthBox;
    JComboBox<String> hireYearBox;

    // ===== RATING =====
    JComboBox<Integer> rateNumberBox;
    JTextField commentField;

    // ===== FOOD SERVICE =====
    JTextField numberOfMealsField;
    JComboBox<String> mealTypeBox;
    JTextField foodBasePriceField;

    // ===== PAYMENT & SERVICES =====
    JComboBox<String> paymentMethodBox;
    JCheckBox foodService;
    JCheckBox laundryService;

    // ===== OUTPUT =====
    JTextPane outputArea;
    JLabel networkLabel;

    // ===== ERROR LABELS =====
    JLabel nameErrorLabel, emailErrorLabel, phoneErrorLabel, ageErrorLabel;
    JLabel nationalIdErrorLabel, addressErrorLabel;
    JLabel roomErrorLabel, nightsErrorLabel, roomPriceErrorLabel, bedsErrorLabel;
    JLabel commentErrorLabel, mealsErrorLabel;

    // ===== DATABASE =====
    private DatabaseManager db;

    // ===== HOTEL & COUNTER =====
    private Hotel hotel;
    private int guestIdCounter = 1;

    // ===== COLORS — warm ivory & deep navy palette =====
    static final Color DEEP_NAVY  = new Color(28,  40,  65);
    static final Color BG         = new Color(245, 243, 238);
    static final Color PANEL_BG   = new Color(255, 253, 248);
    static final Color WHITE      = Color.WHITE;
    static final Color GREEN      = new Color(39,  174, 96);
    static final Color AMBER      = new Color(230, 170, 30);
    static final Color RED_BTN    = new Color(192, 57,  43);
    static final Color ERROR_RED  = new Color(180, 30,  20);
    static final Color GOLD_LINE  = new Color(190, 150, 70);
    static final Color FIELD_BG   = new Color(252, 250, 245);
    static final Color AUTO_FIELD = new Color(235, 232, 220);

    // ===== WIFI CODE GENERATION =====
    private String generateWifiCode() {
        return String.format("%05d", (int)(Math.random() * 100000));
    }

    public HotelGUI() {

        setTitle("Grand Nile Hotel");
        setSize(1300, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        db = new DatabaseManager();
        db.createTables();

        hotel = new Hotel("Grand Nile Hotel");

        // ===== FONTS =====
        Font labelFont  = new Font("Segoe UI", Font.BOLD,  13);
        Font errorFont  = new Font("Segoe UI", Font.PLAIN, 11);
        Font buttonFont = new Font("Segoe UI", Font.BOLD,  14);
        Font titleFont  = new Font("Georgia",  Font.BOLD,  36);
        Font tabFont    = new Font("Segoe UI", Font.BOLD,  12);
        Font fieldFont  = new Font("Segoe UI", Font.PLAIN, 13);
        Font wifiFont   = new Font("Segoe UI", Font.BOLD,  13);

        // ===== MAIN PANEL =====
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BG);

        // ===== HEADER =====
        JLabel title = new JLabel("  GRAND NILE HOTEL  ", SwingConstants.CENTER);
        title.setFont(titleFont);
        title.setForeground(new Color(240, 215, 140));
        JLabel subtitle = new JLabel("Management System", SwingConstants.CENTER);
        subtitle.setFont(new Font("Segoe UI", Font.ITALIC, 14));
        subtitle.setForeground(new Color(200, 200, 210));
        JPanel header = new JPanel(new GridLayout(2, 1, 0, 2));
        header.setBackground(DEEP_NAVY);
        header.setPreferredSize(new Dimension(1000, 90));
        header.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        header.add(title);
        header.add(subtitle);

        // ===== INIT FIELDS =====
        guestNameField       = styledField(fieldFont);
        emailField           = styledField(fieldFont);
        phoneField           = styledField(fieldFont);
        ageField             = styledField(fieldFont);
        nationalIdField      = styledField(fieldFont);
        addressField         = styledField(fieldFont);
        religionBox          = styledCombo(new String[]{"Muslim","Christian"}, fieldFont);
        genderBox            = styledCombo(new String[]{"Male","Female"}, fieldFont);
        maritalStatusBox     = styledCombo(new String[]{"Single","Married","Engaged","Divorced","Widowed"}, fieldFont);

        roomNumberField      = styledField(fieldFont);
        nightsField          = styledField(fieldFont);
        checkInField         = styledField(fieldFont);
        checkOutField        = styledField(fieldFont);
        roomTypeBox          = styledCombo(new String[]{"Single","Double"}, fieldFont);
        roomStatusBox        = styledCombo(new String[]{"Available","Booked","Under Maintenance"}, fieldFont);

        // Auto-price field (non-editable)
        roomPriceField = new JTextField("500.0");
        roomPriceField.setFont(fieldFont);
        roomPriceField.setEditable(false);
        roomPriceField.setBackground(AUTO_FIELD);
        roomPriceField.setForeground(new Color(80, 60, 20));
        roomPriceField.setBorder(BorderFactory.createEmptyBorder(4, 6, 4, 6));

        // Wifi info label
        wifiInfoLabel = new JLabel("Grand Nile WIFI  ·  " + generateWifiCode());
        wifiInfoLabel.setFont(wifiFont);
        wifiInfoLabel.setForeground(new Color(30, 100, 60));
        wifiInfoLabel.setOpaque(false);

        numberOfBedsBox      = styledCombo(new Integer[]{1, 2, 3, 4}, fieldFont);
        viewTypeBox          = styledCombo(new String[]{"Sea View","Garden View","City View","Pool View","Nile View"}, fieldFont);

        staffNameBox         = styledCombo(new String[]{"Hossam","Seif","Omar","Jolyana","Reham"}, fieldFont);
        String[] salaries    = {"3,000","5,000","7,000","10,000","15,000","20,000","25,000","30,000"};
        salaryBox            = styledCombo(salaries, fieldFont);
        roleBox              = styledCombo(new String[]{"Receptionist","Manager","Housekeeper",
                                  "Security","Chef","Bellboy","Concierge","Maintenance"}, fieldFont);
        shiftBox             = styledCombo(new String[]{"Morning","Evening"}, fieldFont);
        String[] days        = new String[31];
        for (int i=0;i<31;i++) days[i]   = String.format("%02d", i+1);
        String[] months      = {"01","02","03","04","05","06","07","08","09","10","11","12"};
        String[] years       = new String[12];
        for (int i=0;i<12;i++) years[i]  = String.valueOf(2015+i);
        hireDayBox           = styledCombo(days,   fieldFont);
        hireMonthBox         = styledCombo(months, fieldFont);
        hireYearBox          = styledCombo(years,  fieldFont);

        rateNumberBox        = styledCombo(new Integer[]{1,2,3,4,5}, fieldFont);
        commentField         = styledField(fieldFont);

        numberOfMealsField   = styledField(fieldFont);
        mealTypeBox          = styledCombo(new String[]{"Breakfast","Lunch","Dinner"}, fieldFont);
        foodBasePriceField   = styledField(fieldFont);

        paymentMethodBox     = styledCombo(new String[]{"Cash","Visa","Credit Card"}, fieldFont);
        foodService          = styledCheck("Food Service",    fieldFont);
        laundryService       = styledCheck("Laundry Service", fieldFont);
        networkLabel         = new JLabel();
        networkLabel.setVisible(false);

        // ===== ERROR LABELS =====
        nameErrorLabel       = makeError(errorFont);
        emailErrorLabel      = makeError(errorFont);
        phoneErrorLabel      = makeError(errorFont);
        ageErrorLabel        = makeError(errorFont);
        nationalIdErrorLabel = makeError(errorFont);
        addressErrorLabel    = makeError(errorFont);
        roomErrorLabel       = makeError(errorFont);
        nightsErrorLabel     = makeError(errorFont);
        roomPriceErrorLabel  = makeError(errorFont);
        bedsErrorLabel       = makeError(errorFont);
        commentErrorLabel    = makeError(errorFont);
        mealsErrorLabel      = makeError(errorFont);

        // ===== AUTO PRICE — update when room type changes =====
        roomTypeBox.addActionListener(e -> {
            String type = roomTypeBox.getSelectedItem().toString();
            roomPriceField.setText(type.equals("Single") ? "500.0" : "800.0");
        });

        // ===== TABS =====
        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(tabFont);
        tabs.setBackground(BG);

        tabs.addTab("Guest Info",  buildGuestTab(labelFont));
        tabs.addTab("Room Info",   buildRoomTab(labelFont));
        tabs.addTab("Staff Info",  buildStaffTab(labelFont));
        tabs.addTab("Rating",      buildRatingTab(labelFont));
        tabs.addTab("Food & Pay",  buildFoodPayTab(labelFont));

        // ===== RIGHT PANEL =====
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createMatteBorder(2, 2, 2, 2, GOLD_LINE), "  Invoice  ",
                TitledBorder.DEFAULT_JUSTIFICATION, TitledBorder.DEFAULT_POSITION,
                new Font("Georgia", Font.BOLD, 14), GOLD_LINE));
        rightPanel.setBackground(PANEL_BG);

        outputArea = new JTextPane();
        outputArea.setEditable(false);
        outputArea.setBackground(PANEL_BG);
        outputArea.setMargin(new Insets(12, 12, 12, 12));
        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBorder(null);
        scrollPane.getViewport().setBackground(PANEL_BG);
        rightPanel.add(scrollPane, BorderLayout.CENTER);

        // ===== CENTER PANEL =====
        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 20, 20));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        centerPanel.setBackground(BG);
        centerPanel.add(tabs);
        centerPanel.add(rightPanel);

        // ===== BUTTONS =====
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 12));
        buttonPanel.setBackground(DEEP_NAVY);

        JButton bookButton    = makeButton("  Book Room",     GREEN,                WHITE,       buttonFont);
        JButton clearButton   = makeButton("  Clear",         AMBER,   Color.BLACK, buttonFont);
        JButton exitButton    = makeButton("  Exit",          RED_BTN, WHITE,       buttonFont);

        buttonPanel.add(bookButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(exitButton);

        // ===== VALIDATIONS =====
        addValidation(guestNameField,     nameErrorLabel,       "[a-zA-Z ]*",    "Name must contain letters only");
        addValidation(nationalIdField,    nationalIdErrorLabel, "[0-9]*",         "National ID must contain numbers only");
        addValidation(addressField,       addressErrorLabel,    "[a-zA-Z0-9, ]*", "Invalid Address");
        addValidation(ageField,           ageErrorLabel,        "[0-9]*",         "Age must contain numbers only");
        addValidation(roomNumberField,    roomErrorLabel,       "[0-9]*",         "Room Number must contain numbers only");
        addValidation(nightsField,        nightsErrorLabel,     "[0-9]*",         "Nights must contain numbers only");

        // Auto fill check-in / check-out from today
        nightsField.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e)  { fill(); }
            public void removeUpdate(DocumentEvent e)  { fill(); }
            public void changedUpdate(DocumentEvent e) { fill(); }
            void fill() {
                String t = nightsField.getText();
                if (t.matches("[0-9]+") && !t.isEmpty()) {
                    int n = Integer.parseInt(t);
                    java.time.LocalDate today = java.time.LocalDate.now();
                    java.time.LocalDate out   = today.plusDays(n);
                    java.time.format.DateTimeFormatter fmt =
                            java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy");
                    checkInField.setText(today.format(fmt));
                    checkOutField.setText(out.format(fmt));
                } else {
                    checkInField.setText("");
                    checkOutField.setText("");
                }
            }
        });
        addValidation(commentField,       commentErrorLabel,    "[a-zA-Z ]*",     "Comment must contain letters only");
        addValidation(numberOfMealsField, mealsErrorLabel,      "[0-9]*",         "Meals must be a number");

        // Email
        emailField.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e)  { v(); }
            public void removeUpdate(DocumentEvent e)  { v(); }
            public void changedUpdate(DocumentEvent e) { v(); }
            void v() {
                String val = emailField.getText();
                emailErrorLabel.setText((val.isEmpty() || val.endsWith("@gmail.com")) ? "" : "Email must end with @gmail.com");
            }
        });

        // Phone + logo
        phoneField.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e)  { vp(); logo(); }
            public void removeUpdate(DocumentEvent e)  { vp(); logo(); }
            public void changedUpdate(DocumentEvent e) { vp(); logo(); }
            void vp() {
                String v = phoneField.getText();
                if (!v.matches("[0-9]*"))   phoneErrorLabel.setText("Phone must contain numbers only");
                else if (v.length() > 11)   phoneErrorLabel.setText("Phone must be 11 digits only");
                else                        phoneErrorLabel.setText("");
            }
            void logo() {
                String p = phoneField.getText();
                try {
                    if      (p.startsWith("010")) setLogo("vodafone.png");
                    else if (p.startsWith("011")) setLogo("etisalat.png");
                    else if (p.startsWith("012")) setLogo("orange.png");
                    else if (p.startsWith("015")) setLogo("we.png");
                    else                          { networkLabel.setIcon(null); networkLabel.setVisible(false); }
                } catch (Exception ex) { networkLabel.setIcon(null); networkLabel.setVisible(false); }
            }
            void setLogo(String f) {
                ImageIcon icon = new ImageIcon(getClass().getResource(f));
                Image img = icon.getImage().getScaledInstance(35, 35, Image.SCALE_SMOOTH);
                networkLabel.setIcon(new ImageIcon(img));
                networkLabel.setVisible(true);
            }
        });

        // ===== BOOK BUTTON =====
        bookButton.addActionListener(e -> {
            try {
                String guestName     = guestNameField.getText();
                String email         = emailField.getText();
                String phone         = phoneField.getText();
                String ageText       = ageField.getText();
                String nationalId    = nationalIdField.getText();
                String address       = addressField.getText();
                String religion      = religionBox.getSelectedItem().toString();
                String gender        = genderBox.getSelectedItem().toString();
                String marital       = maritalStatusBox.getSelectedItem().toString();
                String roomText      = roomNumberField.getText();
                String nightsText    = nightsField.getText();
                String checkIn       = checkInField.getText();
                String checkOut      = checkOutField.getText();
                String roomType      = roomTypeBox.getSelectedItem().toString();
                String roomStatus    = roomStatusBox.getSelectedItem().toString();
                String roomPriceText = roomPriceField.getText();
                String staffName     = staffNameBox.getSelectedItem().toString();
                String salaryText    = salaryBox.getSelectedItem().toString().replace(",","");
                String role          = roleBox.getSelectedItem().toString();
                String shift         = shiftBox.getSelectedItem().toString();
                String hireDate      = hireDayBox.getSelectedItem() + "/" + hireMonthBox.getSelectedItem() + "/" + hireYearBox.getSelectedItem();
                int    rateNumber    = (Integer) rateNumberBox.getSelectedItem();
                String comment       = commentField.getText();
                String mealsText     = numberOfMealsField.getText();
                String mealType      = mealTypeBox.getSelectedItem().toString();
                String paymentMethod = paymentMethodBox.getSelectedItem().toString();

                if (!guestName.matches("[a-zA-Z ]+"))                   { error("Name must contain letters only"); return; }
                if (!email.endsWith("@gmail.com"))                      { error("Email must end with @gmail.com"); return; }
                if (!phone.matches("[0-9]{11}"))                        { error("Phone must be exactly 11 digits"); return; }
                if (!ageText.matches("[0-9]+"))                         { error("Age must be a number"); return; }
                if (!nationalId.matches("[0-9]{14}"))                   { error("National ID must be exactly 14 digits"); return; }
                if (!address.matches("[a-zA-Z0-9, ]+"))                 { error("Invalid Address"); return; }
                if (!roomText.matches("[0-9]+"))                        { error("Room Number must be a number"); return; }
                if (!nightsText.matches("[0-9]+"))                      { error("Nights must be a number"); return; }
                if (!hireDate.matches("[0-9]{2}/[0-9]{2}/[0-9]{4}"))   { error("Hire Date must be DD/MM/YYYY"); return; }
                if (!comment.matches("[a-zA-Z ]+"))                     { error("Comment must contain letters only"); return; }
                if (!mealsText.matches("[0-9]+"))                       { error("Number of Meals must be a number"); return; }

                int    age          = Integer.parseInt(ageText);
                int    roomNum      = Integer.parseInt(roomText);
                int    nights       = Integer.parseInt(nightsText);
                double roomPrice    = Double.parseDouble(roomPriceText);
                int    empId;
                switch (staffName) {
                    case "Hossam":  empId = 1001; break;
                    case "Seif":    empId = 1002; break;
                    case "Omar":    empId = 1003; break;
                    case "Jolyana": empId = 1004; break;
                    case "Reham":   empId = 1005; break;
                    default:        empId = 1000; break;
                }
                double salary       = Double.parseDouble(salaryText);
                int    meals        = Integer.parseInt(mealsText);
                double foodBasePrice = 0;
                if (foodService.isSelected()) {
                    String fbp = foodBasePriceField.getText();
                    if (fbp.matches("[0-9]+(\\.[0-9]+)?") && !fbp.isEmpty()) {
                        foodBasePrice = Double.parseDouble(fbp) * meals;
                    }
                }
                double laundryPrice = laundryService.isSelected() ? 50.0 * nights : 0;
                double totalPrice   = (nights * roomPrice) + foodBasePrice + laundryPrice;
                String wifiText     = wifiInfoLabel.getText();
                int    numBeds      = (Integer) numberOfBedsBox.getSelectedItem();
                String viewType     = viewTypeBox.getSelectedItem().toString();

                // ===================================================
                // ========= CREATE OBJECTS FROM ALL CLASSES =========
                // ===================================================

                // Parent References declared outside try
                Person  guest             = null;
                Room    room              = null;
                Person  staff             = null;
                Booking booking           = null;
                Rating  rating            = null;
                Payment payment           = null;
                Service foodServiceObj    = null;
                Service laundryServiceObj = null;

                try {

                    // --- Guest Object (Parent Reference: Person) ---
                    guest = new Guest(
                            guestIdCounter++,
                            guestName, phone, email,
                            nationalId, address, religion,
                            age, gender, marital
                    );

                    // --- Room Object (Parent Reference: Room) ---
                    if (roomType.equalsIgnoreCase("Single")) {
                        room = new SingleRoom(roomNum, roomType, roomStatus, roomPrice);
                    } else {
                        room = new DoubleRoom(numBeds, viewType, roomNum, roomType, roomStatus, roomPrice);
                    }

                    // --- Staff Object (Parent Reference: Person) ---
                    staff = new Staff(
                            empId, salary, role, shift, hireDate,
                            staffName,
                            "01000000000",
                            "staff@gmail.com",
                            "00000000000000",
                            "Cairo Egypt",
                            "Muslim",
                            30,
                            "Male",
                            "Single"
                    );

                    // --- Booking Object ---
                    booking = new Booking((Guest) guest, (Staff) staff, room, nights, checkIn, checkOut);

                    // --- Rating Object ---
                    rating = new Rating((Guest) guest, rateNumber, comment);

                    // --- Payment Object ---
                    payment = new Payment(booking, paymentMethod);

                    // --- Service Objects (Parent Reference: Service) ---
                    if (foodService.isSelected() && meals > 0 && foodBasePrice > 0) {
                        double perMealPrice = Double.parseDouble(foodBasePriceField.getText());
                        foodServiceObj = new FoodService(meals, mealType, "Food Service", perMealPrice);
                    }
                    if (laundryService.isSelected()) {
                        laundryServiceObj = new LaundryService(nights, "Laundry Service", 50.0);
                    }

                } catch (IllegalArgumentException ex) {
                    error(ex.getMessage());
                    return;
                }

                // --- Invoice Object ---
                Invoice invoice = new Invoice((Guest) guest, payment, booking);
                if (foodServiceObj   != null) invoice.addService(foodServiceObj);
                if (laundryServiceObj != null) invoice.addService(laundryServiceObj);

                // --- Add everything to Hotel Object ---
                hotel.addRoom(room);
                hotel.addBooking(booking);
                hotel.addStaff((Staff) staff);
                hotel.addRating(rating);

                // ===================================================

                outputArea.setText("");
                invTitle("  🏨  GRAND NILE HOTEL\n");
                invTitle("  ══  HOTEL INVOICE  ══\n\n");

                invSection("  👤  GUEST INFORMATION");
                invSep();
                invRow("Name",           guestName);
                invRow("Email",          email);
                invRow("Phone",          phone);
                invRow("Age",            String.valueOf(age));
                invRow("National ID",    nationalId);
                invRow("Address",        address);
                invRow("Religion",       religion);
                invRow("Gender",         gender);
                invRow("Marital Status", marital);

                invSection("  🛏  ROOM DETAILS");
                invSep();
                invRow("Room Number",   String.valueOf(roomNum));
                invRow("Room Type",     roomType);
                invRow("Room Status",   roomStatus);
                invRow("Price / Night", roomPrice   + " EGP");
                invRow("WiFi",          wifiText);
                if (roomType.equalsIgnoreCase("Double")) {
                    invRow("Num of Beds", String.valueOf(numBeds));
                    invRow("View Type",   viewType);
                }
                invRow("Nights",    String.valueOf(nights));
                invRow("Check In",  checkIn);
                invRow("Check Out", checkOut);

                invSection("  👔  STAFF");
                invSep();
                invRow("Staff Name",   staffName);
                invRow("Employee ID",  String.valueOf(empId));
                invRow("Role",         role);
                invRow("Shift",        shift);

                invSection("  ⭐  RATING");
                invSep();
                invRow("Rate",    rateNumber + " / 5");
                invRow("Comment", comment);

                invSection("  🍽  FOOD & SERVICES");
                invSep();
                invRow("Meal Type",    mealType);
                invRow("Num of Meals", String.valueOf(meals));
                invRow("Food Service", foodService.isSelected()    ? "✔  Yes" : "✘  No");
                invRow("Laundry",      laundryService.isSelected() ? "✔  Yes" : "✘  No");

                invSection("  💳  PAYMENT");
                invSep();
                invRow("Method", paymentMethod);

                inv("\n", Color.BLACK, false, 5);
                invBigSep();
                invCostRow("  Room Cost",    (nights * roomPrice) + " EGP");
                if (foodService.isSelected() && foodBasePrice > 0)
                    invCostRow("  Food Cost",    foodBasePrice + " EGP");
                if (laundryService.isSelected())
                    invCostRow("  Laundry Cost", laundryPrice  + " EGP");
                invBigSep();
                invTotal("  TOTAL", totalPrice + " EGP");
                invBigSep();

                db.insertBooking(
                        guestName, email, phone, age,
                        nationalId, address, religion, gender, marital,
                        roomNum, roomType, roomStatus, roomPrice, wifiText,
                        numBeds, viewType,
                        nights, checkIn, checkOut,
                        empId, salary, role, shift, hireDate,
                        rateNumber, comment,
                        mealType, meals, foodBasePrice,
                        foodService.isSelected(), laundryService.isSelected(),
                        paymentMethod, totalPrice);

                // Regenerate WiFi code after each booking
                wifiInfoLabel.setText("Grand Nile WIFI  ·  " + generateWifiCode());

                showStyledMessage("Booking Saved Successfully!", true);

            } catch (Exception ex) {
                showStyledMessage(ex.getMessage(), false);
            }
        });

        // ===== CLEAR BUTTON =====
        clearButton.addActionListener(e -> {
            JTextField[] fields = {guestNameField, emailField, phoneField, ageField,
                nationalIdField, addressField, roomNumberField, nightsField,
                checkInField, checkOutField,
                commentField, numberOfMealsField, foodBasePriceField};
            for (JTextField f : fields) f.setText("");

            roomPriceField.setText("500.0");

            JComboBox[] boxes = {genderBox, maritalStatusBox, roomTypeBox, roomStatusBox,
                shiftBox, mealTypeBox, paymentMethodBox, numberOfBedsBox, viewTypeBox,
                salaryBox, roleBox, hireDayBox, hireMonthBox, hireYearBox, staffNameBox, religionBox};
            for (JComboBox b : boxes) b.setSelectedIndex(0);
            rateNumberBox.setSelectedIndex(0);

            foodService.setSelected(false);
            laundryService.setSelected(false);
            outputArea.setText("");
            networkLabel.setIcon(null);
            networkLabel.setVisible(false);
            wifiInfoLabel.setText("Grand Nile WIFI  ·  " + generateWifiCode());

            JLabel[] errors = {nameErrorLabel, emailErrorLabel, phoneErrorLabel, ageErrorLabel,
                nationalIdErrorLabel, addressErrorLabel, roomErrorLabel, nightsErrorLabel,
                roomPriceErrorLabel, bedsErrorLabel,
                commentErrorLabel, mealsErrorLabel};
            for (JLabel l : errors) l.setText("");
        });

        exitButton.addActionListener(e -> System.exit(0));

        mainPanel.add(header,      BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
        setVisible(true);
    }

    // ===========================
    //        TAB BUILDERS
    // ===========================

    private JScrollPane buildGuestTab(Font lf) {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(PANEL_BG);
        p.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        GridBagConstraints gc = defaultGBC();

        JPanel phonePanel = new JPanel(new BorderLayout());
        phonePanel.setBackground(PANEL_BG);
        phonePanel.add(phoneField,   BorderLayout.CENTER);
        phonePanel.add(networkLabel, BorderLayout.EAST);

        addRow(p, gc, 0, "Guest Name:",     guestNameField,   nameErrorLabel,
                         "National ID:",    nationalIdField,  nationalIdErrorLabel, lf);
        addRow(p, gc, 1, "Email:",          emailField,       emailErrorLabel,
                         "Address:",        addressField,     addressErrorLabel, lf);
        addRow(p, gc, 2, "Phone Number:",   phonePanel,       phoneErrorLabel,
                         "Religion:",       religionBox,      null, lf);
        addRow(p, gc, 3, "Age:",            ageField,         ageErrorLabel,
                         "Gender:",         genderBox,        null, lf);
        addRow(p, gc, 4, "Marital Status:", maritalStatusBox, null,
                         null, null, null, lf);

        return scroll(p);
    }

    private JScrollPane buildRoomTab(Font lf) {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(PANEL_BG);
        p.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        GridBagConstraints gc = defaultGBC();

        addRow(p, gc, 0, "Room Number:",   roomNumberField, roomErrorLabel,
                         "Room Type:",     roomTypeBox,     null, lf);
        addRow(p, gc, 1, "Room Status:",   roomStatusBox,   null,
                         "Price / Night:", roomPriceField,  null, lf);
        addRow(p, gc, 2, "Num of Nights:", nightsField,     nightsErrorLabel,
                         "WiFi Network:",  wifiInfoLabel,   null, lf);
        addRow(p, gc, 3, "Check In:",      checkInField,    null,
                         "Check Out:",     checkOutField,   null, lf);

        JLabel sec = sectionLabel("Double Room Options");
        gc.gridx = 0; gc.gridy = 8; gc.gridwidth = 4;
        gc.insets = new Insets(15, 0, 5, 0);
        p.add(sec, gc);
        gc.gridwidth = 1; gc.insets = new Insets(5, 8, 2, 8);

        addRow(p, gc, 5, "Number of Beds:", numberOfBedsBox, null,
                         "View Type:",      viewTypeBox,     null, lf);

        return scroll(p);
    }

    private JScrollPane buildStaffTab(Font lf) {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(PANEL_BG);
        p.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        GridBagConstraints gc = defaultGBC();

        // Hire date: three combos in one panel
        JPanel hireDatePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        hireDatePanel.setBackground(PANEL_BG);
        hireDatePanel.add(hireDayBox);
        hireDatePanel.add(new JLabel("/") {{ setFont(lf); }});
        hireDatePanel.add(hireMonthBox);
        hireDatePanel.add(new JLabel("/") {{ setFont(lf); }});
        hireDatePanel.add(hireYearBox);

        addRow(p, gc, 0, "Staff Name:", staffNameBox,    null,
                         "Salary:",      salaryBox,       null, lf);
        addRow(p, gc, 1, "Role:",        roleBox,         null,
                         "Shift:",       shiftBox,        null, lf);
        addRow(p, gc, 2, "Hire Date:",   hireDatePanel,   null,
                         null, null, null, lf);

        return scroll(p);
    }

    private JScrollPane buildRatingTab(Font lf) {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(PANEL_BG);
        p.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        GridBagConstraints gc = defaultGBC();

        addRow(p, gc, 0, "Rating (1-5):", rateNumberBox, null,
                         "Comment:",      commentField,  commentErrorLabel, lf);

        return scroll(p);
    }

    private JScrollPane buildFoodPayTab(Font lf) {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBackground(PANEL_BG);
        p.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        GridBagConstraints gc = defaultGBC();

        addRow(p, gc, 0, "Meal Type:",    mealTypeBox,          null,
                         "Num of Meals:", numberOfMealsField,   mealsErrorLabel, lf);
        addRow(p, gc, 1, "Base Price:",   foodBasePriceField,   null,
                         null, null, null, lf);

        JLabel sec = sectionLabel("Payment & Services");
        gc.gridx = 0; gc.gridy = 4; gc.gridwidth = 4;
        gc.insets = new Insets(15, 0, 5, 0);
        p.add(sec, gc);
        gc.gridwidth = 1; gc.insets = new Insets(5, 8, 2, 8);

        addRow(p, gc, 3, "Payment Method:", paymentMethodBox, null,
                         null, null, null, lf);

        JPanel cbPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 0));
        cbPanel.setBackground(PANEL_BG);
        cbPanel.add(foodService);
        cbPanel.add(laundryService);
        gc.gridx = 0; gc.gridy = 7; gc.gridwidth = 4;
        gc.insets = new Insets(10, 0, 0, 0);
        p.add(cbPanel, gc);

        return scroll(p);
    }

    // ===========================
    //       HELPER METHODS
    // ===========================

    private JTextField styledField(Font f) {
        JTextField tf = new JTextField();
        tf.setFont(f);
        tf.setBackground(FIELD_BG);
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 190, 170), 1),
                BorderFactory.createEmptyBorder(4, 6, 4, 6)));
        return tf;
    }

    private <T> JComboBox<T> styledCombo(T[] items, Font f) {
        JComboBox<T> cb = new JComboBox<>(items);
        cb.setFont(f);
        cb.setBackground(FIELD_BG);
        return cb;
    }

    private JCheckBox styledCheck(String text, Font f) {
        JCheckBox cb = new JCheckBox(text);
        cb.setFont(f);
        cb.setBackground(PANEL_BG);
        cb.setForeground(DEEP_NAVY);
        return cb;
    }

    private GridBagConstraints defaultGBC() {
        GridBagConstraints gc = new GridBagConstraints();
        gc.fill    = GridBagConstraints.HORIZONTAL;
        gc.insets  = new Insets(5, 8, 2, 8);
        gc.weightx = 1.0;
        return gc;
    }

    private void addRow(JPanel p, GridBagConstraints gc, int row,
                        String lbl1, Object field1, JLabel err1,
                        String lbl2, Object field2, JLabel err2,
                        Font lf) {
        if (lbl1 != null) {
            JLabel l = new JLabel(lbl1); l.setFont(lf); l.setForeground(DEEP_NAVY);
            gc.gridx = 0; gc.gridy = row * 2; gc.weightx = 0.15; p.add(l, gc);
        }
        if (field1 != null) {
            gc.gridx = 1; gc.gridy = row * 2; gc.weightx = 0.35; p.add((Component)field1, gc);
        }
        if (lbl2 != null) {
            JLabel l = new JLabel(lbl2); l.setFont(lf); l.setForeground(DEEP_NAVY);
            gc.gridx = 2; gc.gridy = row * 2; gc.weightx = 0.15; p.add(l, gc);
        }
        if (field2 != null) {
            gc.gridx = 3; gc.gridy = row * 2; gc.weightx = 0.35; p.add((Component)field2, gc);
        }
        int errRow = row * 2 + 1;
        if (err1 != null) {
            gc.gridx = 1; gc.gridy = errRow; gc.weightx = 0.35;
            gc.insets = new Insets(0, 8, 6, 8); p.add(err1, gc);
            gc.insets = new Insets(5, 8, 2, 8);
        }
        if (err2 != null) {
            gc.gridx = 3; gc.gridy = errRow; gc.weightx = 0.35;
            gc.insets = new Insets(0, 8, 6, 8); p.add(err2, gc);
            gc.insets = new Insets(5, 8, 2, 8);
        }
    }

    private void addValidation(JTextField field, JLabel error, String regex, String msg) {
        field.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e)  { v(); }
            public void removeUpdate(DocumentEvent e)  { v(); }
            public void changedUpdate(DocumentEvent e) { v(); }
            void v() { error.setText(field.getText().matches(regex) ? "" : msg); }
        });
    }

    private JButton makeButton(String text, Color bg, Color fg, Font f) {
        JButton b = new JButton(text);
        b.setBackground(bg); b.setForeground(fg); b.setFont(f);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setPreferredSize(new Dimension(170, 42));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    private JLabel makeError(Font f) {
        JLabel l = new JLabel("");
        l.setForeground(ERROR_RED);
        l.setFont(f);
        return l;
    }

    private JLabel sectionLabel(String text) {
        JLabel l = new JLabel("── " + text + " ──");
        l.setFont(new Font("Segoe UI", Font.ITALIC, 13));
        l.setForeground(GOLD_LINE);
        return l;
    }

    private JScrollPane scroll(JPanel p) {
        JScrollPane sp = new JScrollPane(p);
        sp.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        sp.getVerticalScrollBar().setUnitIncrement(16);
        sp.setBorder(null);
        sp.getViewport().setBorder(null);
        sp.getViewport().setBackground(PANEL_BG);
        return sp;
    }

    private void error(String msg) {
        showStyledMessage(msg, false);
    }

    private void showStyledMessage(String msg, boolean isSuccess) {
        JDialog dialog = new JDialog(this, "", true);
        dialog.setUndecorated(true);
        dialog.setSize(380, 170);
        dialog.setLocationRelativeTo(this);

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(PANEL_BG);
        root.setBorder(BorderFactory.createLineBorder(isSuccess ? new Color(39,174,96) : new Color(180,50,40), 2));

        // Header bar
        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT, 14, 8));
        header.setBackground(isSuccess ? new Color(39,174,96) : new Color(180,50,40));
        JLabel icon = new JLabel(isSuccess ? "✔" : "✖");
        icon.setFont(new Font("Segoe UI", Font.BOLD, 16));
        icon.setForeground(Color.WHITE);
        JLabel title = new JLabel(isSuccess ? "Success" : "Invalid Input");
        title.setFont(new Font("Segoe UI", Font.BOLD, 14));
        title.setForeground(Color.WHITE);
        header.add(icon);
        header.add(title);

        // Message
        JLabel msgLabel = new JLabel("<html><div style='text-align:center;'>" + msg + "</div></html>", SwingConstants.CENTER);
        msgLabel.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        msgLabel.setForeground(DEEP_NAVY);
        msgLabel.setBorder(BorderFactory.createEmptyBorder(14, 20, 6, 20));

        // OK Button
        JButton ok = new JButton("OK");
        ok.setFont(new Font("Segoe UI", Font.BOLD, 13));
        ok.setBackground(isSuccess ? new Color(39,174,96) : DEEP_NAVY);
        ok.setForeground(Color.WHITE);
        ok.setFocusPainted(false);
        ok.setBorderPainted(false);
        ok.setPreferredSize(new Dimension(90, 34));
        ok.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        ok.addActionListener(e -> dialog.dispose());

        JPanel btnPanel = new JPanel();
        btnPanel.setBackground(PANEL_BG);
        btnPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 12, 0));
        btnPanel.add(ok);

        root.add(header,   BorderLayout.NORTH);
        root.add(msgLabel, BorderLayout.CENTER);
        root.add(btnPanel, BorderLayout.SOUTH);

        dialog.add(root);
        dialog.setVisible(true);
    }

    // ===========================
    //    INVOICE STYLE HELPERS
    // ===========================

    private void inv(String text, Color c, boolean bold, int size) {
        StyledDocument doc = outputArea.getStyledDocument();
        Style s = outputArea.addStyle("s", null);
        StyleConstants.setForeground(s, c);
        StyleConstants.setBold(s, bold);
        StyleConstants.setFontFamily(s, "Segoe UI");
        StyleConstants.setFontSize(s, size);
        try { doc.insertString(doc.getLength(), text, s); } catch (Exception ignored) {}
    }

    private void invTitle(String text) {
        inv(text, new Color(190, 150, 70), true, 15);
    }

    private void invSection(String text) {
        inv("\n" + text + "\n", DEEP_NAVY, true, 13);
    }

    private void invSep() {
        inv("  ─────────────────────────────\n", GOLD_LINE, false, 11);
    }

    private void invBigSep() {
        inv("  ══════════════════════════════\n", GOLD_LINE, false, 11);
    }

    private void invRow(String label, String value) {
        inv(String.format("  %-16s", label), new Color(100, 75, 20), true,  13);
        inv(" :  " + value + "\n",            new Color(35,  35, 55), false, 13);
    }

    private void invCostRow(String label, String value) {
        inv(String.format("%-20s", label), new Color(60, 60, 80), true,  13);
        inv("  " + value + "\n",           new Color(60, 60, 80), false, 13);
    }

    private void invTotal(String label, String value) {
        inv(String.format("%-20s", label), GREEN, true, 15);
        inv("  " + value + "\n",           GREEN, true, 15);
    }

    public static void main(String[] args) {
        new HotelGUI();
    }
}