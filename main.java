import java.util.*;

public class main {

    static Scanner sc = new Scanner(System.in);

    // ================= TREE NODE =========================================================

    static class FoodNode {
        String name;
        double price;

        ArrayList<FoodNode> children = new ArrayList<>();

        FoodNode(String name, double price) {
            this.name = name;
            this.price = price;
        }

        void addChild(FoodNode child) {
            children.add(child);
        }
    }

    // ================= FOOD TREE =========================================================

    static FoodNode createMenu() {

        FoodNode root = new FoodNode("Food Menu", 0);

        FoodNode idli = new FoodNode("Idli", 0);
        idli.addChild(new FoodNode("Plain Idli", 30));
        idli.addChild(new FoodNode("Mini Idli", 40));
        idli.addChild(new FoodNode("Sambar Idli", 45));
        root.addChild(idli);

        FoodNode dosa = new FoodNode("Dosa", 0);
        dosa.addChild(new FoodNode("Plain Dosa", 40));
        dosa.addChild(new FoodNode("Masala Dosa", 60));
        dosa.addChild(new FoodNode("Onion Dosa", 55));
        dosa.addChild(new FoodNode("Ghee Dosa", 65));
        root.addChild(dosa);

        FoodNode poori = new FoodNode("Poori", 0);
        poori.addChild(new FoodNode("Plain Poori", 50));
        poori.addChild(new FoodNode("Masala Poori", 60));
        root.addChild(poori);

        FoodNode vegRice = new FoodNode("Veg Rice", 0);
        vegRice.addChild(new FoodNode("Veg Fried Rice", 80));
        vegRice.addChild(new FoodNode("Schezwan Rice", 100));
        vegRice.addChild(new FoodNode("Jeera Rice", 90));
        root.addChild(vegRice);

        FoodNode chicken = new FoodNode("Chicken Rice", 0);
        chicken.addChild(new FoodNode("Chicken Fried Rice", 120));
        chicken.addChild(new FoodNode("Schezwan Chicken Rice", 140));
        chicken.addChild(new FoodNode("Chicken 65 Rice", 150));
        root.addChild(chicken);

        FoodNode tea = new FoodNode("Tea", 0);
        tea.addChild(new FoodNode("Normal Tea", 15));
        tea.addChild(new FoodNode("Ginger Tea", 20));
        tea.addChild(new FoodNode("Masala Tea", 25));
        root.addChild(tea);

        FoodNode coffee = new FoodNode("Coffee", 0);
        coffee.addChild(new FoodNode("Normal Coffee", 20));
        coffee.addChild(new FoodNode("Filter Coffee", 25));
        root.addChild(coffee);

        FoodNode sandwich = new FoodNode("Sandwich", 0);
        sandwich.addChild(new FoodNode("Veg Sandwich", 60));
        sandwich.addChild(new FoodNode("Cheese Sandwich", 80));
        sandwich.addChild(new FoodNode("Grilled Sandwich", 90));
        root.addChild(sandwich);

        FoodNode burger = new FoodNode("Burger", 0);
        burger.addChild(new FoodNode("Veg Burger", 90));
        burger.addChild(new FoodNode("Cheese Burger", 110));
        burger.addChild(new FoodNode("Paneer Burger", 120));
        root.addChild(burger);

        FoodNode juice = new FoodNode("Fresh Juice", 0);
        juice.addChild(new FoodNode("Orange Juice", 50));
        juice.addChild(new FoodNode("Apple Juice", 60));
        juice.addChild(new FoodNode("Mango Juice", 55));
        root.addChild(juice);

        return root;
    }

    static FoodNode foodRoot = createMenu();

    // ================= ORDER DETAILS =====================================================

    static String customerName = "";
    static int tokenNumber = 100;
    static String orderStatus = "No Order";

    static ArrayList<String> orderedItems = new ArrayList<>();
    static ArrayList<Integer> orderedQuantities = new ArrayList<>();
    static ArrayList<Double> orderedPrices = new ArrayList<>();

    // ================= SAFE NUMBER INPUT ==================================================

    static int getNumber() {

        while (true) {
            try {
                return sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Enter numbers only.");
                sc.nextLine();
            }
        }
    }

    // ================= MAIN METHOD =======================================================

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("      SMART CANTEEN SYSTEM");
        System.out.println("================================");

        while (true) {

            System.out.print("Enter your name: ");
            customerName = sc.nextLine();

            if (customerName.matches("[a-zA-Z ]+")
                    && !customerName.trim().isEmpty()) {
                break;
            }

            System.out.println("Invalid name! Enter alphabets only.");
        }

        int choice;

        do {

            System.out.println("\n========== STUDENT MENU ==========");
            System.out.println("1. View Food Menu");
            System.out.println("2. Place New Order");
            System.out.println("3. View My Order");
            System.out.println("4. Track My Order");
            System.out.println("5. Cancel Order");
            System.out.println("6. Canteen Admin");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");

            choice = getNumber();

            if (choice < 1 || choice > 7) {
                System.out.println("Invalid input!");
                continue;
            }

            switch (choice) {

                case 1:
                    viewMenu();
                    break;

                case 2:
                    placeOrder();
                    break;

                case 3:
                    viewOrder();
                    break;

                case 4:
                    trackOrder();
                    break;

                case 5:
                    cancelOrder();
                    break;

                case 6:
                    adminMenu();
                    break;

                case 7:
                    System.out.println("Thank you, " + customerName + "!");
                    System.out.println("Have a nice day!");
                    break;
            }

        } while (choice != 7);

        sc.close();
    }

    // ================= VIEW FOOD MENU ====================================================

    static void viewMenu() {

        System.out.println("\n========== FOOD MENU ==========");

        for (int i = 0; i < foodRoot.children.size(); i++) {

            FoodNode food = foodRoot.children.get(i);

            System.out.println((i + 1) + ". " + food.name);
        }
    }

    // ================= PLACE ORDER =======================================================

    static void placeOrder() {

        if (!orderedItems.isEmpty()
                && !orderStatus.equals("Completed")
                && !orderStatus.equals("Cancelled")) {

            System.out.println("You already have an active order!");
            System.out.println("Token: " + tokenNumber);
            System.out.println("Status: " + orderStatus);
            System.out.printf("Total: Rs. %.2f%n", calculateTotal());
            return;
        }

        orderedItems.clear();
        orderedQuantities.clear();
        orderedPrices.clear();

        viewMenu();

        while (true) {

            System.out.print("\nEnter food number (0 to finish): ");

            int choice = getNumber();

            if (choice == 0) {
                break;
            }

            if (choice < 1 || choice > foodRoot.children.size()) {
                System.out.println("Invalid food choice!");
                continue;
            }

            FoodNode selectedFood =
                    foodRoot.children.get(choice - 1);

            System.out.println("\n" + selectedFood.name + " Varieties:");

            for (int i = 0; i < selectedFood.children.size(); i++) {

                FoodNode variety = selectedFood.children.get(i);

                System.out.printf("%d. %-25s Rs. %.2f%n",
                        i + 1, variety.name, variety.price);
            }

            System.out.print("Select variety: ");

            int varietyChoice = getNumber();

            if (varietyChoice < 1
                    || varietyChoice > selectedFood.children.size()) {

                System.out.println("Invalid variety!");
                continue;
            }

            FoodNode selectedVariety =
                    selectedFood.children.get(varietyChoice - 1);

            System.out.print("Enter quantity: ");

            int quantity = getNumber();

            if (quantity <= 0) {
                System.out.println("Invalid quantity!");
                continue;
            }

            orderedItems.add(selectedVariety.name);
            orderedQuantities.add(quantity);
            orderedPrices.add(selectedVariety.price);

            System.out.println("Item added: " + selectedVariety.name);
            System.out.println("Quantity: " + quantity);

            System.out.printf("Current Total: Rs. %.2f%n",
                    calculateTotal());
        }

        if (orderedItems.isEmpty()) {
            System.out.println("No items were ordered.");
            return;
        }

        tokenNumber++;
        orderStatus = "Order Placed";

        showBill();

        System.out.println("Order successfully placed!");
        System.out.println("Your token number is: " + tokenNumber);
    }

    // ================= SHOW BILL =========================================================

    static void showBill() {

        System.out.println("\n========== ORDER CONFIRMED ==========");
        System.out.println("Customer: " + customerName);
        System.out.println("Token: " + tokenNumber);

        for (int i = 0; i < orderedItems.size(); i++) {

            double total =
                    orderedPrices.get(i) * orderedQuantities.get(i);

            System.out.printf("%-25s x %d = Rs. %.2f%n",
                    orderedItems.get(i),
                    orderedQuantities.get(i), total);
        }

        System.out.printf("TOTAL AMOUNT: Rs. %.2f%n", calculateTotal());
        System.out.println("STATUS: " + orderStatus);
    }

    // ================= CALCULATE TOTAL =====================================================

    static double calculateTotal() {

        double total = 0;

        for (int i = 0; i < orderedItems.size(); i++) {

            total += orderedPrices.get(i) * orderedQuantities.get(i);
        }

        return total;
    }

    // ================= VIEW ORDER ========================================================

    static void viewOrder() {

        if (orderedItems.isEmpty()) {
            System.out.println("You don't have an order.");
            return;
        }

        System.out.println("\n========== MY ORDER ==========");
        System.out.println("Customer: " + customerName);
        System.out.println("Token: " + tokenNumber);
        System.out.println("Status: " + orderStatus);

        for (int i = 0; i < orderedItems.size(); i++) {

            double total =
                    orderedPrices.get(i) * orderedQuantities.get(i);

            System.out.printf("%-25s x %d = Rs. %.2f%n",
                    orderedItems.get(i),
                    orderedQuantities.get(i), total);
        }

        System.out.printf("TOTAL: Rs. %.2f%n", calculateTotal());
    }

    // ================= TRACK ORDER =======================================================

    static void trackOrder() {

        if (orderedItems.isEmpty()) {
            System.out.println("No order found.");
            return;
        }

        System.out.println("\n========== ORDER TRACKING ==========");
        System.out.println("Token Number: " + tokenNumber);

        if (orderStatus.equals("Order Placed")) {

            System.out.println("✓ Order Placed");
            System.out.println("→ Preparing");
            System.out.println("→ Ready");
            System.out.println("→ Completed");

        } else if (orderStatus.equals("Preparing")) {

            System.out.println("✓ Order Placed");
            System.out.println("✓ Preparing");
            System.out.println("→ Ready");
            System.out.println("→ Completed");

        } else if (orderStatus.equals("Ready")) {

            System.out.println("✓ Order Placed");
            System.out.println("✓ Preparing");
            System.out.println("✓ Ready");
            System.out.println("→ Completed");

        } else if (orderStatus.equals("Completed")) {

            System.out.println("✓ Order Placed");
            System.out.println("✓ Preparing");
            System.out.println("✓ Ready");
            System.out.println("✓ Completed");

        } else if (orderStatus.equals("Cancelled")) {

            System.out.println("✓ Order Placed");
            System.out.println("✗ Cancelled");
        }

        System.out.println("CURRENT STATUS: " + orderStatus);
    }

    // ================= CANCEL ORDER ======================================================

    static void cancelOrder() {

        if (orderedItems.isEmpty()) {
            System.out.println("No order found.");
            return;
        }

        if (orderStatus.equals("Completed")
                || orderStatus.equals("Ready")) {

            System.out.println("This order cannot be cancelled.");
            return;
        }

        if (orderStatus.equals("Cancelled")) {
            System.out.println("Order is already cancelled.");
            return;
        }

        System.out.print("Are you sure? (yes/no): ");

        String answer = sc.next();

        if (answer.equalsIgnoreCase("yes")) {

            orderStatus = "Cancelled";
            System.out.println("Order cancelled successfully.");

        } else {

            System.out.println("Order cancellation stopped.");
        }
    }

    // ================= ADMIN MENU ========================================================

    static void adminMenu() {

        System.out.print("Enter admin password: ");

        String password = sc.next();

        if (!password.equals("admin123")) {

            System.out.println("Wrong password!");
            return;
        }

        System.out.println("Admin login successful!");

        int choice;

        do {

            System.out.println("\n========== ADMIN MENU ==========");
            System.out.println("1. View Current Order");
            System.out.println("2. Start Preparing");
            System.out.println("3. Mark Order Ready");
            System.out.println("4. Complete Order");
            System.out.println("5. Back to Student Menu");

            System.out.print("Enter choice: ");

            choice = getNumber();

            if (choice < 1 || choice > 5) {
                System.out.println("Invalid input!");
                continue;
            }

            switch (choice) {

                case 1:
                    adminViewOrder();
                    break;

                case 2:
                    adminUpdateStatus("Preparing");
                    break;

                case 3:
                    adminUpdateStatus("Ready");
                    break;

                case 4:
                    adminUpdateStatus("Completed");
                    break;

                case 5:
                    System.out.println("Returning to Student Menu...");
                    break;
            }

        } while (choice != 5);
    }

    // ================= ADMIN VIEW ORDER ==================================================

    static void adminViewOrder() {

        if (orderedItems.isEmpty()) {
            System.out.println("There are no orders.");
            return;
        }

        System.out.println("\n========== CURRENT ORDER ==========");
        System.out.println("Customer: " + customerName);
        System.out.println("Token: " + tokenNumber);
        System.out.println("Status: " + orderStatus);

        for (int i = 0; i < orderedItems.size(); i++) {

            System.out.println(orderedItems.get(i) + " x "
                    + orderedQuantities.get(i));
        }

        System.out.printf("Total: Rs. %.2f%n", calculateTotal());
    }

    // ================= ADMIN UPDATE STATUS ===============================================

    static void adminUpdateStatus(String newStatus) {

        if (orderedItems.isEmpty()) {
            System.out.println("No order available.");
            return;
        }

        if (orderStatus.equals("Cancelled")) {
            System.out.println("This order has been cancelled.");
            return;
        }

        if (orderStatus.equals("Completed")) {
            System.out.println("This order is already completed.");
            return;
        }

        orderStatus = newStatus;

        System.out.println("Token " + tokenNumber
                + " status changed to: " + orderStatus);
    }
}
