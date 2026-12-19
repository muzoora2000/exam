public class CostDemo {
    public static void main(String[] args) {
        int qty = 4;
        double unitPrice = 12500.50;
        boolean isTaxable = true;
        String item = "Router";

        double total = qty * unitPrice;
        if (isTaxable) {
            total = total + (total * 0.18);
        }
        System.out.println("Item     : " + item);
        System.out.println("Total    : UGX " + total);
    }
}
