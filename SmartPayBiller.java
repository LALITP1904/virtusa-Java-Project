import java.util.Scanner;
interface Billable {
    double calculateTotal(int units);
}
class UtilityBill implements Billable {
    public double calculateTotal(int units) {
        double total = 0;
        if (units <= 100) {
            total = units * 1.0;
        } 
        else if (units <= 300) {
            total = (100 * 1.0) + (units - 100) * 2.0;
        } 
        else {
            total = (100 * 1.0) + (200 * 2.0) + (units - 300) * 5.0;
        }
        return total;
    }
}
public class SmartPayBiller {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UtilityBill bill = new UtilityBill();
        System.out.println("===== Welcome to SmartPay Utility Biller =====");
        while (true) {
            System.out.print("\nEnter Customer Name (or type 'Exit' to quit): ");
            String name = sc.nextLine();
            if (name.equalsIgnoreCase("Exit")) {
                System.out.println("Exiting SmartPay... Thank you!");
                break;
            }
            System.out.print("Enter Previous Meter Reading: ");
            int prev = sc.nextInt();
            System.out.print("Enter Current Meter Reading: ");
            int curr = sc.nextInt();
            sc.nextLine(); 
            if (prev > curr) {
                System.out.println("Error: Previous reading cannot be greater than current reading!");
                continue;
            }
            int units = curr - prev;
            double totalAmount = bill.calculateTotal(units);
            double tax = totalAmount * 0.10;
            double finalAmount = totalAmount + tax;
            System.out.println("\n===== DIGITAL RECEIPT =====");
            System.out.println("Customer Name   : " + name);
            System.out.println("Units Consumed  : " + units);
            System.out.println("Base Amount     : $" + totalAmount);
            System.out.println("Tax (10%)       : $" + tax);
            System.out.println("Final Total     : $" + finalAmount);
            System.out.println("============================");
        }
        sc.close();
    }
}