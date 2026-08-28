public class Sale {

    private int saleId;
    private int medicineId;
    private String medicineName;
    private int quantity;
    private double price;
    private double total;
    private String saleDate;


    // Constructor for creating a new sale
    public Sale(
            int medicineId,
            String medicineName,
            int quantity,
            double price,
            double total) {

        this.medicineId = medicineId;
        this.medicineName = medicineName;
        this.quantity = quantity;
        this.price = price;
        this.total = total;
    }


    // Constructor for retrieving sale from database
    public Sale(
            int saleId,
            int medicineId,
            String medicineName,
            int quantity,
            double price,
            double total,
            String saleDate) {

        this.saleId = saleId;
        this.medicineId = medicineId;
        this.medicineName = medicineName;
        this.quantity = quantity;
        this.price = price;
        this.total = total;
        this.saleDate = saleDate;
    }


    public int getSaleId() {
        return saleId;
    }

    public int getMedicineId() {
        return medicineId;
    }

    public String getMedicineName() {
        return medicineName;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public double getTotal() {
        return total;
    }

    public String getSaleDate() {
        return saleDate;
    }
}