public class Billing {

    public static double calculateTotal(
            double price,
            int quantity) {

        return price * quantity;
    }


    public static void printBill(
            Medicine medicine,
            int quantity,
            double total,
            int remainingStock) {

        System.out.println();

        System.out.println(
                "================================="
        );

        System.out.println(
                "           PHARMACY BILL"
        );

        System.out.println(
                "================================="
        );

        System.out.println(
                "Medicine : "
                        + medicine.getName()
        );

        System.out.printf(
                "Price    : Rs.%.2f%n",
                medicine.getPrice()
        );

        System.out.println(
                "Quantity : "
                        + quantity
        );

        System.out.println(
                "---------------------------------"
        );

        System.out.printf(
                "TOTAL    : Rs.%.2f%n",
                total
        );

        System.out.println(
                "---------------------------------"
        );

        System.out.println(
                "Remaining Stock: "
                        + remainingStock
        );

        System.out.println(
                "================================="
        );
    }
}