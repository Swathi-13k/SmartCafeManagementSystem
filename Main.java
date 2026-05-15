import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== WELCOME TO SMART CAFÉ =====");

        System.out.print("Enter Customer Name: ");
        String customerName = sc.nextLine();

        ArrayList<MenuItem> menu = new ArrayList<>();

        menu.add(new MenuItem(1, "Coffee", 50));
        menu.add(new MenuItem(2, "Burger", 120));
        menu.add(new MenuItem(3, "Pizza", 200));
        menu.add(new MenuItem(4, "Sandwich", 80));

        int totalBill = 0;

        while (true) {

            System.out.println("\n====== SMART CAFÉ MENU ======");

            for (MenuItem item : menu) {
                item.displayItem();
            }

            System.out.println("5. Exit");

            System.out.print("\nEnter Item Number: ");
            int choice = sc.nextInt();

            if (choice == 5) {
                break;
            }

            boolean found = false;

            for (MenuItem item : menu) {

                if (item.id == choice) {

                    System.out.print("Enter Quantity: ");
                    int quantity = sc.nextInt();

                    int itemTotal = item.price * quantity;

                    totalBill += itemTotal;

                    System.out.println(quantity + " " + item.name + "(s) Added Successfully!");
                    System.out.println("Item Total: ₹" + itemTotal);

                    found = true;
                }
            }

            if (!found) {
                System.out.println("Invalid Item!");
            }

            System.out.println("Current Bill: ₹" + totalBill);
        }

        System.out.println("\n========== FINAL BILL ==========");
        System.out.println("Customer Name: " + customerName);
        System.out.println("Total Amount: ₹" + totalBill);
        System.out.println("Thank You! Visit Again!");
    }
}