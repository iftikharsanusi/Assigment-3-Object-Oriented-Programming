public class ElectricCar extends RentalCar {

    private int batteryCapacity;

    public ElectricCar(String carId, String brand, String model, String plateNumber,
                       double dailyRate, int mileage, boolean isAvailable, int batteryCapacity) {
        super(carId, brand, model, plateNumber, dailyRate, mileage, isAvailable);
        this.batteryCapacity = batteryCapacity;
    }

    // Fixed getter return type from double to int
    public int getBatteryCapacity() { return batteryCapacity; }
    public void setBatteryCapacity(int batteryCapacity) { this.batteryCapacity = batteryCapacity; }

    public void chargeBattery() {
        System.out.println(useSpecialFeature());
    }

    @Override
    public String getCarInfo() {
        return super.getCarInfo()
                + "Car Type      : Electric Car (EV)\n"
                + "Battery Size  : " + batteryCapacity + " kWh\n"
                + "----------------------------------\n";
    }

    // Overridden method: RM 20.00 EV Green Discount
    @Override
    public double calculateTotalCost(int days) {
        return Math.max(0.0, (getDailyRate() * days) - 20.00);
    }

    @Override
    public String getPriceNote() {
        return "EV Green Discount of RM 20.00 applied!";
    }

    // Overridden method: 40,000 km battery service limit
    @Override
    public String getServiceStatus() {
        if (getMileage() >= 40000) {
            return "EV Alert: " + getBrand() + " " + getModel() + " needs battery service (Mileage: " + getMileage() + " km).";
        } else {
            return "EV Status: " + getBrand() + " " + getModel() + " battery is healthy (Mileage: " + getMileage() + " km).";
        }
    }

    @Override
    public String useSpecialFeature() {
        return getBrand() + " " + getModel() + " is now charging its " + batteryCapacity + " kWh battery to 100%.";
    }

    @Override
    public String toString() {
        return getCarId() + " - " + getBrand() + " " + getModel() + " (Electric EV)";
    }
}