package solid.OCP;

import java.util.ArrayList;
import java.util.List;

class Product {
    public String name;
    public double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

class ShoppingCart {
    private List<Product> products = new ArrayList<>();

    public void addProduct(Product p) {
        products.add(p);
    }

    public List<Product> geProducts() {
        return products;
    }

    public double CalcTotalPrice() {
        double total = 0;
        for (Product p : products) {
            total += p.price;
        }
        return total;
    }
}

class CartInvoicePrinter {
    private ShoppingCart sc;

    public CartInvoicePrinter(ShoppingCart sc) {
        this.sc = sc;
    }

    public void printInvoice() {
        System.out.println("Shopping Cart Invoice");
        for (Product p : sc.geProducts()) {
            System.out.println(p.name + " - Rs. " + p.price);
        }
        System.out.println("Total Price: " + sc.CalcTotalPrice());
    }
}

class CartDbStorage {
    private ShoppingCart sc;

    public CartDbStorage(ShoppingCart sc) {
        this.sc = sc;
    }

    // Voilation of OCP as it is getting modified every time new db is introduced
    // for storage.
    void saveToSQLdb() {
        System.out.println("Saving to SQL database...");
    }

    void saveToMongodb() {
        System.out.println("Saving to Mongodb database...");
    }

    void saveToFile() {
        System.out.println("Saving to file...");
    }
}

class OCP_voilation {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();

        cart.addProduct(new Product("Laptop", 50000));
        cart.addProduct(new Product("Mouse", 2000));

        CartInvoicePrinter printer = new CartInvoicePrinter(cart);
        printer.printInvoice();

        CartDbStorage storage = new CartDbStorage(cart);
        storage.saveToSQLdb();
        storage.saveToMongodb();
        storage.saveToFile();

    }
}