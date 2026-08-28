import java.sql.Connection;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        try {

            Connection connection =
                    DatabaseConnection.getConnection();

            MedicineDAO medicineDAO =
                    new MedicineDAO(connection);

            SaleDAO saleDAO =
                    new SaleDAO(connection);

            System.out.println(
                    "================================="
            );

            System.out.println(
                    " PHARMACY INVENTORY MANAGEMENT"
            );

            System.out.println(
                    "================================="
            );

            System.out.println(
                    "Connected to MySQL successfully!"
            );


            boolean running = true;


            while (running) {

                System.out.println();
                System.out.println(
                        "========== MAIN MENU =========="
                );

                System.out.println(
                        "1. Add Medicine"
                );

                System.out.println(
                        "2. View Medicines"
                );

                System.out.println(
                        "3. Search Medicine"
                );

                System.out.println(
                        "4. Update Stock"
                );

                System.out.println(
                        "5. Delete Medicine"
                );

                System.out.println(
                        "6. Check Expiry"
                );

                System.out.println(
                        "7. Billing"
                );

                System.out.println(
                        "8. Low Stock Alert"
                );

                System.out.println(
                        "9. View Sales History"
                );

                System.out.println(
                        "10. Exit"
                );


                int choice =
                        readInt(
                                scanner,
                                "Enter your choice: "
                        );


                switch (choice) {

                    case 1:

                        addMedicine(
                                medicineDAO,
                                scanner
                        );

                        break;


                    case 2:

                        viewMedicines(
                                medicineDAO
                        );

                        break;


                    case 3:

                        searchMedicine(
                                medicineDAO,
                                scanner
                        );

                        break;


                    case 4:

                        updateStock(
                                medicineDAO,
                                scanner
                        );

                        break;


                    case 5:

                        deleteMedicine(
                                medicineDAO,
                                scanner
                        );

                        break;


                    case 6:

                        checkExpiry(
                                medicineDAO
                        );

                        break;


                    case 7:

                        billing(
                                medicineDAO,
                                saleDAO,
                                scanner
                        );

                        break;


                    case 8:

                        lowStockAlert(
                                medicineDAO
                        );

                        break;


                    case 9:

                        viewSalesHistory(
                                saleDAO
                        );

                        break;


                    case 10:

                        System.out.println();

                        System.out.println(
                                "Thank you for using the system."
                        );

                        running = false;

                        break;


                    default:

                        System.out.println();

                        System.out.println(
                                "Invalid choice! "
                                + "Please choose 1-10."
                        );
                }
            }


            connection.close();

            scanner.close();


        } catch (Exception e) {

            System.out.println();

            System.out.println(
                    "Database operation failed!"
            );

            e.printStackTrace();
        }
    }


    // ==========================================
    // ADD MEDICINE
    // ==========================================

    public static void addMedicine(
            MedicineDAO medicineDAO,
            Scanner scanner) throws Exception {

        System.out.println();

        System.out.println(
                "========== ADD MEDICINE =========="
        );


        System.out.print(
                "Medicine name: "
        );

        String name =
                scanner.nextLine();


        if (name.trim().isEmpty()) {

            System.out.println(
                    "Medicine name cannot be empty."
            );

            return;
        }


        System.out.print(
                "Category: "
        );

        String category =
                scanner.nextLine();


        if (category.trim().isEmpty()) {

            System.out.println(
                    "Category cannot be empty."
            );

            return;
        }


        double price =
                readDouble(
                        scanner,
                        "Price: "
                );


        if (price < 0) {

            System.out.println(
                    "Price cannot be negative."
            );

            return;
        }


        int quantity =
                readInt(
                        scanner,
                        "Quantity: "
                );


        if (quantity < 0) {

            System.out.println(
                    "Quantity cannot be negative."
            );

            return;
        }


        System.out.print(
                "Expiry date (YYYY-MM-DD): "
        );

        String expiryDate =
                scanner.nextLine();


        try {

            LocalDate.parse(
                    expiryDate
            );

        } catch (Exception e) {

            System.out.println(
                    "Invalid expiry date format."
            );

            System.out.println(
                    "Please use YYYY-MM-DD."
            );

            return;
        }


        Medicine medicine =
                new Medicine(
                        name,
                        category,
                        price,
                        quantity,
                        expiryDate
                );


        medicineDAO.addMedicine(
                medicine
        );


        System.out.println();

        System.out.println(
                "Medicine added successfully!"
        );
    }


    // ==========================================
    // VIEW MEDICINES
    // ==========================================

    public static void viewMedicines(
            MedicineDAO medicineDAO)
            throws Exception {

        System.out.println();

        System.out.println(
                "========== MEDICINE INVENTORY =========="
        );


        List<Medicine> medicines =
                medicineDAO.getAllMedicines();


        if (medicines.isEmpty()) {

            System.out.println(
                    "No medicines found."
            );

            return;
        }


        for (Medicine medicine :
                medicines) {

            System.out.println(
                    "-----------------------------------------"
            );


            System.out.println(
                    "ID       : "
                            + medicine.getMedicineId()
            );


            System.out.println(
                    "Name     : "
                            + medicine.getName()
            );


            System.out.println(
                    "Category : "
                            + medicine.getCategory()
            );


            System.out.printf(
                    "Price    : Rs.%.2f%n",
                    medicine.getPrice()
            );


            System.out.println(
                    "Quantity : "
                            + medicine.getQuantity()
            );


            System.out.println(
                    "Expiry   : "
                            + medicine.getExpiryDate()
            );
        }


        System.out.println(
                "-----------------------------------------"
        );
    }


    // ==========================================
    // SEARCH MEDICINE
    // ==========================================

    public static void searchMedicine(
            MedicineDAO medicineDAO,
            Scanner scanner)
            throws Exception {

        System.out.println();

        System.out.println(
                "========== SEARCH MEDICINE =========="
        );


        System.out.print(
                "Enter medicine name: "
        );

        String name =
                scanner.nextLine();


        if (name.trim().isEmpty()) {

            System.out.println(
                    "Please enter a medicine name."
            );

            return;
        }


        List<Medicine> medicines =
                medicineDAO.searchMedicine(
                        name
                );


        if (medicines.isEmpty()) {

            System.out.println(
                    "Medicine not found."
            );

            return;
        }


        for (Medicine medicine :
                medicines) {

            System.out.println(
                    "-----------------------------------------"
            );


            System.out.println(
                    "ID       : "
                            + medicine.getMedicineId()
            );


            System.out.println(
                    "Name     : "
                            + medicine.getName()
            );


            System.out.println(
                    "Category : "
                            + medicine.getCategory()
            );


            System.out.printf(
                    "Price    : Rs.%.2f%n",
                    medicine.getPrice()
            );


            System.out.println(
                    "Quantity : "
                            + medicine.getQuantity()
            );


            System.out.println(
                    "Expiry   : "
                            + medicine.getExpiryDate()
            );
        }


        System.out.println(
                "-----------------------------------------"
        );
    }


    // ==========================================
    // UPDATE STOCK
    // ==========================================

    public static void updateStock(
            MedicineDAO medicineDAO,
            Scanner scanner)
            throws Exception {

        System.out.println();

        System.out.println(
                "========== UPDATE STOCK =========="
        );


        int id =
                readInt(
                        scanner,
                        "Enter medicine ID: "
                );


        int quantity =
                readInt(
                        scanner,
                        "Enter new quantity: "
                );


        if (quantity < 0) {

            System.out.println(
                    "Quantity cannot be negative."
            );

            return;
        }


        boolean updated =
                medicineDAO.updateStock(
                        id,
                        quantity
                );


        if (updated) {

            System.out.println();

            System.out.println(
                    "Stock updated successfully!"
            );

        } else {

            System.out.println();

            System.out.println(
                    "Medicine ID not found."
            );
        }
    }


    // ==========================================
    // DELETE MEDICINE
    // ==========================================

    public static void deleteMedicine(
            MedicineDAO medicineDAO,
            Scanner scanner)
            throws Exception {

        System.out.println();

        System.out.println(
                "========== DELETE MEDICINE =========="
        );


        int id =
                readInt(
                        scanner,
                        "Enter medicine ID: "
                );


        boolean deleted =
                medicineDAO.deleteMedicine(
                        id
                );


        if (deleted) {

            System.out.println();

            System.out.println(
                    "Medicine deleted successfully!"
            );

        } else {

            System.out.println();

            System.out.println(
                    "Medicine ID not found."
            );
        }
    }


    // ==========================================
    // CHECK EXPIRY
    // ==========================================

    public static void checkExpiry(
            MedicineDAO medicineDAO)
            throws Exception {

        System.out.println();

        System.out.println(
                "========== EXPIRY STATUS =========="
        );


        List<Medicine> medicines =
                medicineDAO.getAllMedicines();


        if (medicines.isEmpty()) {

            System.out.println(
                    "No medicines found."
            );

            return;
        }


        LocalDate today =
                LocalDate.now();


        for (Medicine medicine :
                medicines) {

            LocalDate expiry =
                    LocalDate.parse(
                            medicine.getExpiryDate()
                    );


            System.out.println(
                    "-----------------------------------------"
            );


            System.out.println(
                    "ID     : "
                            + medicine.getMedicineId()
            );


            System.out.println(
                    "Name   : "
                            + medicine.getName()
            );


            System.out.println(
                    "Expiry : "
                            + medicine.getExpiryDate()
            );


            if (expiry.isBefore(today)) {

                System.out.println(
                        "Status : EXPIRED"
                );

            } else if (
                    !expiry.isAfter(
                            today.plusDays(30)
                    )
            ) {

                System.out.println(
                        "Status : EXPIRING SOON"
                );

            } else {

                System.out.println(
                        "Status : SAFE"
                );
            }
        }


        System.out.println(
                "-----------------------------------------"
        );
    }


    // ==========================================
    // BILLING
    // ==========================================

    public static void billing(
            MedicineDAO medicineDAO,
            SaleDAO saleDAO,
            Scanner scanner)
            throws Exception {

        System.out.println();

        System.out.println(
                "========== BILLING =========="
        );


        int id =
                readInt(
                        scanner,
                        "Enter medicine ID: "
                );


        int sellQuantity =
                readInt(
                        scanner,
                        "Enter quantity to sell: "
                );


        if (sellQuantity <= 0) {

            System.out.println(
                    "Quantity must be greater than 0."
            );

            return;
        }


        Medicine medicine =
                medicineDAO.getMedicineById(
                        id
                );


        if (medicine == null) {

            System.out.println(
                    "Medicine ID not found."
            );

            return;
        }


        int availableQuantity =
                medicine.getQuantity();


        if (sellQuantity >
                availableQuantity) {

            System.out.println();

            System.out.println(
                    "Insufficient stock!"
            );

            System.out.println(
                    "Available quantity: "
                            + availableQuantity
            );

            return;
        }


        double total =
                Billing.calculateTotal(
                        medicine.getPrice(),
                        sellQuantity
                );


        int newQuantity =
                availableQuantity
                        - sellQuantity;


        boolean updated =
                medicineDAO.updateStock(
                        id,
                        newQuantity
                );


        if (!updated) {

            System.out.println(
                    "Unable to update stock."
            );

            return;
        }


        Sale sale =
                new Sale(
                        medicine.getMedicineId(),
                        medicine.getName(),
                        sellQuantity,
                        medicine.getPrice(),
                        total
                );


        saleDAO.addSale(
                sale
        );


        Billing.printBill(
                medicine,
                sellQuantity,
                total,
                newQuantity
        );


        System.out.println();

        System.out.println(
                "Sale saved successfully!"
        );
    }


    // ==========================================
    // LOW STOCK ALERT
    // ==========================================

    public static void lowStockAlert(
            MedicineDAO medicineDAO)
            throws Exception {

        System.out.println();

        System.out.println(
                "========== LOW STOCK ALERT =========="
        );


        List<Medicine> medicines =
                medicineDAO.getAllMedicines();


        boolean lowStockFound = false;


        for (Medicine medicine :
                medicines) {

            if (medicine.getQuantity()
                    <= 5) {

                lowStockFound = true;


                System.out.println(
                        "-----------------------------------------"
                );


                System.out.println(
                        "ID       : "
                                + medicine.getMedicineId()
                );


                System.out.println(
                        "Medicine : "
                                + medicine.getName()
                );


                System.out.println(
                        "Quantity : "
                                + medicine.getQuantity()
                );


                System.out.println(
                        "WARNING: LOW STOCK"
                );
            }
        }


        if (!lowStockFound) {

            System.out.println(
                    "No medicines have low stock."
            );
        }


        System.out.println(
                "-----------------------------------------"
        );
    }


    // ==========================================
    // VIEW SALES HISTORY
    // ==========================================

    public static void viewSalesHistory(
            SaleDAO saleDAO)
            throws Exception {

        System.out.println();

        System.out.println(
                "========== SALES HISTORY =========="
        );


        List<Sale> sales =
                saleDAO.getAllSales();


        if (sales.isEmpty()) {

            System.out.println(
                    "No sales found."
            );

            return;
        }


        for (Sale sale : sales) {

            System.out.println(
                    "-----------------------------------------"
            );


            System.out.println(
                    "Sale ID      : "
                            + sale.getSaleId()
            );


            System.out.println(
                    "Medicine ID  : "
                            + sale.getMedicineId()
            );


            System.out.println(
                    "Medicine     : "
                            + sale.getMedicineName()
            );


            System.out.println(
                    "Quantity     : "
                            + sale.getQuantity()
            );


            System.out.printf(
                    "Price        : Rs.%.2f%n",
                    sale.getPrice()
            );


            System.out.printf(
                    "Total        : Rs.%.2f%n",
                    sale.getTotal()
            );


            System.out.println(
                    "Sale Date    : "
                            + sale.getSaleDate()
            );
        }


        System.out.println(
                "-----------------------------------------"
        );
    }


    // ==========================================
    // SAFE INTEGER INPUT
    // ==========================================

    public static int readInt(
            Scanner scanner,
            String message) {

        while (true) {

            System.out.print(message);


            if (scanner.hasNextInt()) {

                int value =
                        scanner.nextInt();

                scanner.nextLine();

                return value;

            } else {

                System.out.println(
                        "Invalid input! "
                                + "Please enter a number."
                );

                scanner.nextLine();
            }
        }
    }


    // ==========================================
    // SAFE DOUBLE INPUT
    // ==========================================

    public static double readDouble(
            Scanner scanner,
            String message) {

        while (true) {

            System.out.print(message);


            if (scanner.hasNextDouble()) {

                double value =
                        scanner.nextDouble();

                scanner.nextLine();

                return value;

            } else {

                System.out.println(
                        "Invalid input! "
                                + "Please enter a valid price."
                );

                scanner.nextLine();
            }
        }
    }
}