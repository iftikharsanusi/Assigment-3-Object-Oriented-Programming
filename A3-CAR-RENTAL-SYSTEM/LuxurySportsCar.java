public class LuxurySportsCar extends RentalCar {

    private int horsepower;

    public LuxurySportsCar(String carId, String brand, String model, String plateNumber,
                           double dailyRate, int mileage, boolean isAvailable, int horsepower) {
        super(carId, brand, model, plateNumber, dailyRate, mileage, isAvailable);
        this.horsepower = horsepower;
    }

    public int getHorsepower() { return horsepower; }
    public void setHorsepower(int horsepower) { this.horsepower = horsepower; }

    public void activateSportMode() {
        System.out.println(useSpecialFeature());
    }

    @Override
    public String getCarInfo() {
        return super.getCarInfo()
                + "Car Type      : Luxury Sports Car\n"
                + "Horsepower    : " + horsepower + " HP\n"
                + "----------------------------------\n";
    }

    // Overridden method: +RM 100.00 Luxury Insurance Fee
    @Override
    public double calculateTotalCost(int days) {
        return (getDailyRate() * days) + 100.00;
    }

    @Override
    public String getPriceNote() {
        return "Luxury Insurance Fee of RM 100.00 added!";
    }

    // Overridden method: 30,000 km engine tuning limit
    @Override
    public String getServiceStatus() {
        if (getMileage() >= 30000) {
            return "Sports Alert: " + getBrand() + " " + getModel() + " needs engine tuning (Mileage: " + getMileage() + " km).";
        } else {
            return "Sports Status: " + getBrand() + " " + getModel() + " engine is ready (Mileage: " + getMileage() + " km).";
        }
    }

    @Override
    public String useSpecialFeature() {
        return getBrand() + " " + getModel() + " Sport Mode ON! Engine roaring at " + horsepower + " HP!";
    }

    @Override
    public String toString() {
        return getCarId() + " - " + getBrand() + " " + getModel() + " (Luxury Sports)";
    }
}