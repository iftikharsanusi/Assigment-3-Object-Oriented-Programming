public class RentalCar {

    // Private attributes (Encapsulation)
    private String carId;
    private String brand;
    private String model;
    private String plateNumber;
    private double dailyRate;
    private int mileage;
    private boolean isAvailable;

    // Default Constructor (Lamborghini Axia)
    public RentalCar() {
        this.carId = "C001";
        this.brand = "Lamborghini";
        this.model = "Axia";
        this.plateNumber = "MLK 0404";
        this.dailyRate = 100.00;
        this.mileage = 10000;
        this.isAvailable = true;
    }

    // Parameterized Constructor
    public RentalCar(String carId, String brand, String model, String plateNumber,
                     double dailyRate, int mileage, boolean isAvailable) {
        this.carId = carId;
        this.brand = brand;
        this.model = model;
        this.plateNumber = plateNumber;
        this.dailyRate = dailyRate;
        this.mileage = mileage;
        this.isAvailable = isAvailable;
    }

    // Getters and Setters
    public String getCarId() { return carId; }
    public void setCarId(String carId) { this.carId = carId; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public String getPlateNumber() { return plateNumber; }
    public void setPlateNumber(String plateNumber) { this.plateNumber = plateNumber; }

    public double getDailyRate() { return dailyRate; }
    public void setDailyRate(double dailyRate) {
        if (dailyRate > 0) {
            this.dailyRate = dailyRate;
        }
    }

    public int getMileage() { return mileage; }
    public void setMileage(int mileage) { this.mileage = mileage; }

    public boolean getIsAvailable() { return isAvailable; }
    public void setIsAvailable(boolean isAvailable) { this.isAvailable = isAvailable; }

    // --- Polymorphic Methods (Overridden by ElectricCar & LuxurySportsCar) ---

    public String getCarInfo() {
        return "----------------------------------\n"
                + "Car ID        : " + carId + "\n"
                + "Brand & Model : " + brand + " " + model + "\n"
                + "Plate Number  : " + plateNumber + "\n"
                + String.format("Daily Rate    : RM %.2f%n", dailyRate)
                + "Mileage       : " + mileage + " km\n"
                + "Status        : " + (isAvailable ? "Available" : "Rented Out") + "\n";
    }

    public void displayCarInfo() {
        System.out.println(getCarInfo());
    }

    public double calculateTotalCost(int days) {
        return dailyRate * days;
    }

    public String getPriceNote() {
        return "Standard Rate (No extra surcharge or discount)";
    }

    public String getServiceStatus() {
        if (mileage >= 50000) {
            return "Alert: " + brand + " " + model + " needs servicing (Mileage: " + mileage + " km).";
        } else {
            return "Status: " + brand + " " + model + " is in good condition (Mileage: " + mileage + " km).";
        }
    }

    public void checkServiceStatus() {
        System.out.println(getServiceStatus());
    }

    public String useSpecialFeature() {
        return brand + " " + model + " Standard Driving Mode active.";
    }

    // Displays readable text inside JComboBox
    @Override
    public String toString() {
        return carId + " - " + brand + " " + model + " (Standard)";
    }
}