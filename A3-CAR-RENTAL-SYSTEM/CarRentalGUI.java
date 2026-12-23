import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;

public class CarRentalGUI extends JFrame {

    // Polymorphic Array: Base-class RentalCar references holding Base & Derived objects
    private RentalCar[] fleet;
    private Customer customer;
    private RentalInvoice invoice1;
    private ServiceRecord service1;
    private int invoiceNumber = 100;

    // Swing GUI Components (9 diverse components)
    private JComboBox<RentalCar> carComboBox;
    private JTextField customerIdField;
    private JTextField nameField;
    private JTextField daysField;
    private JCheckBox gpsCheckBox;
    private JRadioButton cashRadio;
    private JRadioButton onlineRadio;
    private JTextArea outputArea;

    public CarRentalGUI() {
        // 1. Initialize exact Assignment 2 objects
        RentalCar car1 = new RentalCar(); // Lamborghini Axia
        RentalCar car2 = new ElectricCar("C002", "Tesla", "Saga EV", "EV 2026", 150.00, 45000, true, 75);
        RentalCar car3 = new LuxurySportsCar("C003", "McLaren", "Myvi", "SRG 1010", 300.00, 35000, true, 600);
        fleet = new RentalCar[]{ car1, car2, car3 };

        customer = new Customer("CUST01", "Iftikhar", "012-3456789");
        invoice1 = new RentalInvoice("INV-100", 0.0);
        service1 = new ServiceRecord("SRV-01", "Rafiq", 250.00);

        // 2. Basic JFrame Setup
        setTitle("Car Rental System - OOP Assignment 3");
        setSize(820, 520);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // 3. TOP HEADER (JPanel + JLabel)
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(25, 55, 100));
        headerPanel.setBorder(new EmptyBorder(10, 10, 10, 10));
        JLabel titleLabel = new JLabel("CAR RENTAL MANAGEMENT SYSTEM");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setForeground(Color.WHITE);
        headerPanel.add(titleLabel);
        add(headerPanel, BorderLayout.NORTH);

        // 4. LEFT INPUT FORM (Simple GridLayout)
            JPanel formPanel = new JPanel(new GridLayout(7, 2, 8, 12));        formPanel.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(5, 10, 5, 5),
                new TitledBorder("Rental Details")
        ));

        formPanel.add(new JLabel("Select Car:"));
        carComboBox = new JComboBox<>(fleet);
        formPanel.add(carComboBox);

        formPanel.add(new JLabel("Customer ID:"));
        customerIdField = new JTextField(customer.getCustomerId());
        formPanel.add(customerIdField);

        formPanel.add(new JLabel("Customer Name:"));
        nameField = new JTextField(customer.getName());
        formPanel.add(nameField);

        formPanel.add(new JLabel("Rental Days:"));
        daysField = new JTextField("3");
        formPanel.add(daysField);

        formPanel.add(new JLabel("Extra Add-On:"));
        gpsCheckBox = new JCheckBox("GPS (+RM 20/day)");
        formPanel.add(gpsCheckBox);

        formPanel.add(new JLabel("Payment Method:"));
        JPanel radioPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        cashRadio = new JRadioButton("Cash", true);
        onlineRadio = new JRadioButton("Online");
        ButtonGroup payGroup = new ButtonGroup();
        payGroup.add(cashRadio);
        payGroup.add(onlineRadio);
        radioPanel.add(cashRadio);
        radioPanel.add(onlineRadio);
        formPanel.add(radioPanel);

        JButton rentBtn = new JButton("Rent Car");
        rentBtn.setBackground(new Color(30, 100, 175));
        rentBtn.setForeground(Color.WHITE);
        JButton returnBtn = new JButton("Return Car");
        formPanel.add(rentBtn);
        formPanel.add(returnBtn);

        add(formPanel, BorderLayout.WEST);

        // 5. RIGHT OUTPUT AREA (JTextArea + JScrollPane)
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        outputArea.setMargin(new Insets(10, 10, 10, 10));
        outputArea.setText("Welcome to the Car Rental System!\nSelect a car on the left and click a button below.\n");

        JScrollPane scrollPane = new JScrollPane(outputArea);
        scrollPane.setBorder(BorderFactory.createCompoundBorder(
                new EmptyBorder(5, 5, 5, 10),
                new TitledBorder("System Output & Receipt")
        ));
        add(scrollPane, BorderLayout.CENTER);

        // 6. BOTTOM ACTION BUTTONS (Simple FlowLayout)
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton viewAllBtn = new JButton("View All Cars");
        JButton updateRateBtn = new JButton("Update Daily Rate");
        JButton serviceBtn = new JButton("Check Service Status");
        JButton featureBtn = new JButton("Customer Detail");
        JButton clearBtn = new JButton("Clear");

        bottomPanel.add(viewAllBtn);
        bottomPanel.add(updateRateBtn);
        bottomPanel.add(serviceBtn);
        bottomPanel.add(featureBtn);
        bottomPanel.add(clearBtn);
        add(bottomPanel, BorderLayout.SOUTH);

        // 7. EVENT HANDLERS (Invoking Polymorphic Methods)
        rentBtn.addActionListener(e -> handleRentCar());
        returnBtn.addActionListener(e -> handleReturnCar());
        viewAllBtn.addActionListener(e -> handleViewAllCars());
        updateRateBtn.addActionListener(e -> handleUpdateRate());
        serviceBtn.addActionListener(e -> handleCheckService());
        featureBtn.addActionListener(e -> handleSpecialFeature());
        clearBtn.addActionListener(e -> outputArea.setText(""));
    }

    // ==================== EVENT HANDLER METHODS ====================

    private void handleRentCar() {
        // POLYMORPHIC REFERENCE: Base class type holding actual subclass object
        RentalCar selectedCar = (RentalCar) carComboBox.getSelectedItem();

        if (!selectedCar.getIsAvailable()) {
            JOptionPane.showMessageDialog(this, "Sorry! This car is already rented out.");
            return;
        }

        String custId = customerIdField.getText().trim();
        String custName = nameField.getText().trim();

        if (custId.isEmpty() || custName.isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "Please enter both Customer ID and Customer Name."
            );
            return;
        }

        try {
            int days = Integer.parseInt(daysField.getText().trim());
            if (days <= 0) {
                JOptionPane.showMessageDialog(this, "Rental days must be at least 1.");
                return;
            }

            customer.setCustomerId(custId);
            customer.setName(custName);
            boolean addGps = gpsCheckBox.isSelected();
            String payment = cashRadio.isSelected() ? "Cash" : "Online Banking";

            // POLYMORPHIC METHOD CALL inside GUI event handler
            double total = selectedCar.calculateTotalCost(days);
            if (addGps) {
                total += 20.00 * days;
            }

            selectedCar.setIsAvailable(false);
            invoice1.setInvoiceId("INV-" + (invoiceNumber++));
            invoice1.setTotalAmount(total);

            outputArea.setText(invoice1.getReceipt(customer, selectedCar, days, addGps, payment));

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid whole number for Rental Days.");
        }
    }

    private void handleReturnCar() {
        RentalCar selectedCar = (RentalCar) carComboBox.getSelectedItem();

        if (selectedCar.getIsAvailable()) {
            JOptionPane.showMessageDialog(this, "This car is already in the garage.");
            return;
        }

        String input = JOptionPane.showInputDialog(this, "Enter distance driven (km):");
        if (input == null) return; // User clicked Cancel

        try {
            int distance = Integer.parseInt(input.trim());
            if (distance < 0) {
                JOptionPane.showMessageDialog(this, "Distance cannot be negative.");
                return;
            }
            selectedCar.setMileage(selectedCar.getMileage() + distance);
            selectedCar.setIsAvailable(true);

            // Polymorphic call to check service status right after returning
            outputArea.setText("Car returned successfully!\n"
                    + "Car         : " + selectedCar.getBrand() + " " + selectedCar.getModel() + "\n"
                    + "New Mileage : " + selectedCar.getMileage() + " km\n\n"
                    + selectedCar.getServiceStatus() + "\n");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number for distance.");
        }
    }

    private void handleViewAllCars() {
        StringBuilder sb = new StringBuilder("=== ALL RENTAL CARS ===\n\n");
        // Polymorphic loop: calls overridden getCarInfo() for each car
        for (RentalCar car : fleet) {
            sb.append(car.getCarInfo()).append("\n");
        }
        outputArea.setText(sb.toString());
    }

    private void handleUpdateRate() {
        RentalCar selectedCar = (RentalCar) carComboBox.getSelectedItem();
        String input = JOptionPane.showInputDialog(this,
                "Enter new Daily Rate (RM) for " + selectedCar.getBrand() + " " + selectedCar.getModel() + ":");
        if (input == null) return;

        try {
            double newRate = Double.parseDouble(input.trim());
            if (newRate <= 0) {
                JOptionPane.showMessageDialog(this, "Invalid rate! Rate must be more than RM 0.");
                return;
            }
            selectedCar.setDailyRate(newRate);
            outputArea.setText("Daily rate updated!\n\n" + selectedCar.getCarInfo());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid numeric rate.");
        }
    }

    private void handleCheckService() {
        StringBuilder sb = new StringBuilder("=== CHECKING SERVICE STATUS ===\n\n");
        // Polymorphic loop: checks 50,000 km (Standard), 40,000 km (EV), 30,000 km (Luxury)
        for (RentalCar car : fleet) {
            sb.append("[").append(car.getClass().getSimpleName()).append("] ")
              .append(car.getServiceStatus()).append("\n");
        }
        sb.append(service1.getServiceLog());
        outputArea.setText(sb.toString());
    }

private void handleSpecialFeature() {

    StringBuilder sb = new StringBuilder();

    sb.append("=== CUSTOMER DETAILS ===\n");
    sb.append(customer.getCustomerInfo()).append("\n");

    outputArea.setText(sb.toString());
}

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CarRentalGUI app = new CarRentalGUI();
            app.setVisible(true);
        });
    }
}