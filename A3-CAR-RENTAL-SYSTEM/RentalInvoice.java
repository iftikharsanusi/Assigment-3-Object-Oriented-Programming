public class RentalInvoice {

    private String invoiceId;
    private double totalAmount;

    public RentalInvoice(String invoiceId, double totalAmount) {
        this.invoiceId = invoiceId;
        this.totalAmount = totalAmount;
    }

    public String getInvoiceId() { return invoiceId; }
    public void setInvoiceId(String invoiceId) { this.invoiceId = invoiceId; }

    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }

    // Uses polymorphic RentalCar parameter to build GUI receipt
    public String getReceipt(Customer customer, RentalCar car, int days,
                             boolean addGps, String paymentMethod) {
        StringBuilder sb = new StringBuilder();
        sb.append("========== RENTAL RECEIPT ==========\n");
        sb.append("Invoice ID     : ").append(invoiceId).append("\n");
        sb.append("Customer ID    : ").append(customer.getCustomerId()).append("\n");
        sb.append("Customer Name  : ").append(customer.getName()).append("\n");
        sb.append("Phone Number   : ").append(customer.getPhoneNumber()).append("\n");
        sb.append("Payment Method : ").append(paymentMethod).append("\n");
        sb.append("Rented Car     : ").append(car.getBrand()).append(" ").append(car.getModel()).append("\n");
        sb.append("Total Days     : ").append(days).append(" day(s)\n");
        sb.append("------------------------------------\n");
        sb.append("Daily Rate Breakdown:\n");
        for (int i = 1; i <= days; i++) {
            sb.append(String.format("  Day %d : RM %.2f%n", i, car.getDailyRate()));
        }
        sb.append("Note           : ").append(car.getPriceNote()).append("\n");
        if (addGps) {
            sb.append(String.format("GPS Add-On     : +RM %.2f (RM 20/day)%n", 20.0 * days));
        }
        sb.append("------------------------------------\n");
        sb.append(String.format("Total Price    : RM %.2f%n", totalAmount));
        sb.append("====================================\n");
        sb.append("[Polymorphism Check]\n");
        sb.append("Reference Type : RentalCar\n");
        sb.append("Actual Object  : ").append(car.getClass().getSimpleName()).append("\n");
        return sb.toString();
    }

    public void printReceipt(String customerName, String carName, int days) {
        System.out.println("\n========= RENTAL RECEIPT =========");
        System.out.println("Invoice ID    : " + invoiceId);
        System.out.println("Customer Name : " + customerName);
        System.out.println("Rented Car    : " + carName);
        System.out.println("Total Days    : " + days + " day(s)");
        System.out.println("Total Price   : RM " + totalAmount);
        System.out.println("==================================");
    }
}