import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Product> products = new ArrayList<>();
        int choice;

        do {
            System.out.println("\n--- Campus Cafe Inventory ---");
            System.out.println("1. Add product");
            System.out.println("2. Display all products");
            System.out.println("3. Total stock value");
            System.out.println("4. Average price");
            System.out.println("5. Restock a product");
            System.out.println("6. Duplicate a product");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            choice = sc.nextInt();
            sc.nextLine();

            if (choice < 0 || choice > 6) {
                System.out.println("Invalid choice, try again.");
            }

            switch (choice) {
                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Price: ");
                    double price = sc.nextDouble();
                    System.out.print("Quantity: ");
                    int quantity = sc.nextInt();
                    sc.nextLine();

                    if (price <= 0 || quantity < 0) {
                        System.out.println("Error: price must be greater than 0 and quantity cannot be negative.");
                    } else {
                        products.add(new Product(name, price, quantity));
                        System.out.println("Product added successfully.");
                    }
                    break;

                case 2:
                    if (products.isEmpty()) {
                        System.out.println("No products available.");
                    } else {
                        for (int i = 0; i < products.size(); i++) {
                            System.out.print((i + 1) + ". ");
                            products.get(i).display();
                        }
                    }
                    break;

                case 3:
                    if (products.isEmpty()) {
                        System.out.println("No products available.");
                    } else {
                        double totalValue = 0;
                        for (int i = 0; i < products.size(); i++) {
                            totalValue += products.get(i).stockValue();
                        }
                        System.out.println("Total stock value: Rs " + totalValue);
                    }
                    break;

                case 4:
                    if (products.isEmpty()) { 
                        System.out.println("No products available.");
                    } else {
                        double totalPrice = 0;
                        for (int i = 0; i < products.size(); i++) {
                            totalPrice += products.get(i).price;
                        }
                        double average = totalPrice / products.size();
                        System.out.println("Average price: " + average);
                        System.out.println("Rounded down: " + (int) average);
                    }
                    break;

                case 5:
                    System.out.print("Product number: ");
                    int num = sc.nextInt();
                    System.out.print("Quantity to add: ");
                    int extra = sc.nextInt();
                    sc.nextLine();

                    if (num < 1 || num > products.size()) {
                        System.out.println("Error: invalid product number.");
                    } else if (extra <= 0) {
                        System.out.println("Error: quantity to add must be greater than 0.");
                    } else {
                        products.get(num - 1).quantity += extra;
                        System.out.println("Product restocked successfully.");
                    }
                    break;

                case 6:
                    System.out.print("Product number: ");
                    int n = sc.nextInt();
                    sc.nextLine();

                    if (n < 1 || n > products.size()) {
                        System.out.println("Error: invalid product number.");
                    } else {
                        Product copy = new Product(products.get(n - 1));
                        copy.name = copy.name + " (copy)";
                        System.out.print("New name (press Enter to keep \"" + copy.name + "\"): ");
                        String newName = sc.nextLine();
                        if (!newName.isBlank()) {
                            copy.name = newName; 
                        }
                        products.add(copy);
                        System.out.println("Product duplicated successfully.");
                    }
                    break;

                case 0:
                    System.out.println("Goodbye!");
                    break;
            }
        } while (choice != 0);

        System.out.println("Products created in total: " + Product.totalProducts);
    }
}
