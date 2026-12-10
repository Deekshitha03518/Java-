import java.util.Scanner;

class Product {
    String productName;
    double price;
    int quantity;

    void inputProductDetails(Scanner sc) {
        System.out.print("Enter product name: ");
        productName = sc.next();

        System.out.print("Enter price: ");
        price = sc.nextDouble();

        System.out.print("Enter quantity: ");
        quantity = sc.nextInt();
    }

    double getTotal(int q) {
        return price * q;
    }
}

public class OnlineShopping {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of products:");
        int n = sc.nextInt();

        Product[] products = new Product[n];
        int[] cart = new int[n];

        for (int i = 0; i < n; i++) {
            products[i] = new Product();
            System.out.println("Enter details of product " + (i + 1));
            products[i].inputProductDetails(sc);
        }

        int choice;

        do {
            System.out.println("\n1. Browse Products");
            System.out.println("2. Add to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Get Total Bill");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    for (int i = 0; i < n; i++) {
                        System.out.println((i + 1) + ". "
                                + products[i].productName
                                + " - Rs." + products[i].price);
                    }
                    break;

                case 2:
                    System.out.print("Enter product number: ");
                    int p = sc.nextInt();

                    if (p >= 1 && p <= 3) {
                        System.out.print("Enter quantity: ");
                        int q = sc.nextInt();

                        if (q > 0) {
                            cart[p - 1] += q;
                            System.out.println("Product added to cart!");
                        } else {
                            System.out.println("Invalid quantity!");
                        }
                    } else {
                        System.out.println("Invalid product number!");
                    }
                    break;

                case 3:
                    System.out.println("Your Cart:");
                    for (int i = 0; i < n; i++) {
                        if (cart[i] > 0) {
                            System.out.println(products[i].productName
                                    + " x " + cart[i]);
                        }
                    }
                    break;

                case 4:
                    double total = 0;

                    for (int i = 0; i < n; i++) {
                        total += products[i].getTotal(cart[i]);
                    }

                    System.out.println("Total Bill: Rs." + total);
                    break;

                case 5:
                    System.out.println("Thank you for shopping!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}