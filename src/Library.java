class Book {
    String title;
    double price;
    int quantity;

    // Default constructor
    Book() {
        title = "Unknown";
        price = 0;
        quantity = 0;
    }

    // Parameterized constructor
    Book(String title, double price, int quantity) {
        this.title = title;
        this.price = price;
        this.quantity = quantity;
    }

    // Display book details
    void display() {
        System.out.println("Title: " + title);
        System.out.println("Price: " + price);
        System.out.println("Quantity: " + quantity);
    }

    // Calculate total price
    double calculateTotal() {
        return price * quantity;
    }
}

// Child class
class DiscountBook extends Book {

    DiscountBook(String title, double price, int quantity) {
        super(title, price, quantity);
    }

    // Overriding calculateTotal()
    @Override
    double calculateTotal() {
        double originalPrice = super.calculateTotal();
        return originalPrice - (originalPrice * 0.10);
    }
}

public class Library {
    public static void main(String[] args) {

        // First object using default constructor
        Book b1 = new Book();

        // Second object using parameterized constructor
        DiscountBook b2 = new DiscountBook("Java Programming", 500, 2);

        System.out.println("Book Details:");
        b1.display();
        System.out.println("Total Price: " + b1.calculateTotal());

        System.out.println("\nDiscount Book Details:");
        b2.display();
        System.out.println("Total Price after 10% discount: "
                + b2.calculateTotal());
    }
}