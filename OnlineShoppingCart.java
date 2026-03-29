package SYNTECXHUB;
import java.util.*;

class Product {
    String name;
    double price;

    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

public class OnlineShoppingCart {

    // Store products list
    static ArrayList<Product> products = new ArrayList<>();

    // Cart -> Product name + Quantity
    static HashMap<String, Integer> cart = new HashMap<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Adding sample products
        products.add(new Product("Laptop", 50000));
        products.add(new Product("Mobile", 20000));
        products.add(new Product("Headphones", 2000));
        products.add(new Product("Keyboard", 1500));

        int choice;

        do {
            System.out.println("\n===== ONLINE SHOPPING CART =====");
            System.out.println("1. View Products");
            System.out.println("2. Add to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Calculate Total");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    viewProducts();
                    break;

                case 2:
                    addToCart(sc);
                    break;

                case 3:
                    viewCart();
                    break;

                case 4:
                    calculateTotal();
                    break;

                case 5:
                    System.out.println("Thank you for shopping!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again!");
            }

        } while (choice != 5);

        sc.close();
    }

    // View available products
    static void viewProducts() {
        System.out.println("\nAvailable Products:");
        for (int i = 0; i < products.size(); i++) {
            System.out.println((i + 1) + ". " + products.get(i).name +
                    " - ₹" + products.get(i).price);
        }
    }

    // Add item to cart
    static void addToCart(Scanner sc) {
        viewProducts();
        System.out.print("Enter product number: ");
        int index = sc.nextInt() - 1;

        if (index >= 0 && index < products.size()) {
            Product p = products.get(index);

            System.out.print("Enter quantity: ");
            int qty = sc.nextInt();

            cart.put(p.name, cart.getOrDefault(p.name, 0) + qty);

            System.out.println(p.name + " added to cart!");
        } else {
            System.out.println("Invalid product selection!");
        }
    }

    // View cart
    static void viewCart() {
        if (cart.isEmpty()) {
            System.out.println("\nCart is empty!");
            return;
        }

        System.out.println("\nYour Cart:");
        for (String item : cart.keySet()) {
            System.out.println(item + " - Quantity: " + cart.get(item));
        }
    }

    // Calculate total price
    static void calculateTotal() {
        double total = 0;

        for (Product p : products) {
            if (cart.containsKey(p.name)) {
                total += p.price * cart.get(p.name);
            }
        }

        System.out.println("\nTotal Price: ₹" + total);
    }
}