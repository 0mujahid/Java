
public class Product {
    private String productId;
    private String productName;
    private double price;

    public Product(String productId, String productName, double price) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
    }

    public void displayInfo() {
        System.out.println("Product ID: " + productId);
        System.out.println("Product Name: " + productName);
        System.out.println("Price: " + price);
        System.out.println("-----------------------------");
    }

   
    public static void main(String[] args) {
        // Creating Product objects
        Product p1 = new Product("P101", "Laptop", 85000.0);
        Product p2 = new Product("P102", "Smartphone", 32000.0);

        p1.displayInfo();
        p2.displayInfo();
    }
}
