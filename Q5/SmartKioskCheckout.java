import java.util.Scanner;

public class SmartKioskCheckout {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== SMART KIOSK =====");
        System.out.println("1. Data Bundle  - UGX 5,000");
        System.out.println("2. Voice Combo  - UGX 10,000");
        System.out.println("3. Fiber Top-Up - UGX 25,000");
        System.out.print("Select package: ");
        int choice = sc.nextInt();

        double price;
        String packageName;

        switch (choice) {
            case 1:
                price = 5000;
                packageName = "Data Bundle";
                break;
            case 2:
                price = 10000;
                packageName = "Voice Combo";
                break;
            case 3:
                price = 25000;
                packageName = "Fiber Top-Up";
                break;
            default:
                System.out.println("Invalid choice. Exiting...");
                sc.close();
                return;
        }

        System.out.print("Are you a verified student? (true/false): ");
        boolean isVerified = sc.nextBoolean();

        System.out.print("Enter wallet balance (UGX): ");
        double balance = sc.nextDouble();

        double payable = price;

        if (isVerified) {
            if (price >= 10000) {
                payable = price - (price * 0.12);
                System.out.println("12% student discount applied.");
            }
        }

        System.out.printf("Package : %s%n", packageName);
        System.out.printf("Payable : UGX %,.2f%n", payable);

        if (balance >= payable) {
            balance = balance - payable;
            System.out.printf("Payment successful. New balance: UGX %,.2f%n", balance);
        } else {
            System.out.println("WARNING: Insufficient funds. Please top up your wallet.");
        }

        sc.close();
    }
}
