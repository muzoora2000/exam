import java.util.Scanner;

public class TellerReceiptGenerator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter customer full name: ");
        String name = sc.nextLine();

        System.out.print("Enter item description: ");
        String item = sc.nextLine();

        System.out.print("Enter unit price (UGX): ");
        double unitPrice = sc.nextDouble();

        System.out.print("Enter quantity: ");
        int qty = sc.nextInt();

        double subtotal = unitPrice * qty;
        double vat = subtotal * 0.18;
        double grandTotal = subtotal + vat;

        System.out.println("\n==========================================");
        System.out.println("            TELLER RECEIPT");
        System.out.println("==========================================");
        System.out.printf("Customer\t: %s%n", name);
        System.out.printf("Item\t\t: %s%n", item);
        System.out.printf("Unit Price\t: UGX %,15.2f%n", unitPrice);
        System.out.printf("Quantity\t: %d%n", qty);
        System.out.println("------------------------------------------");
        System.out.printf("Subtotal\t: UGX %,15.2f%n", subtotal);
        System.out.printf("VAT (18%%)\t: UGX %,15.2f%n", vat);
        System.out.println("------------------------------------------");
        System.out.printf("GRAND TOTAL\t: UGX %,15.2f%n", grandTotal);
        System.out.println("==========================================");
        System.out.println("\tThank you for banking with us!");

        sc.close();
    }
}
