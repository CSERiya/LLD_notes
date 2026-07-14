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

interface dbPersistance {
    void save(ShoppingCart cart);
}

class SQLPersistance implements dbPersistance {
    @Override
    public void save(ShoppingCart cart) {
        System.out.println("Saving shopping cart to SQL DB...");
    }
}

class MongoDBPersistance implements dbPersistance {
    @Override
    public void save(ShoppingCart cart) {
        System.out.println("Saving shopping cart to MongoDB...");
    }
}

class FilePersistance implements dbPersistance {
    @Override
    public void save(ShoppingCart cart) {
        System.out.println("Saving shopping cart to a file...");
    }
}

class OCP_validation {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();

        cart.addProduct(new Product("Laptop", 50000));
        cart.addProduct(new Product("Mouse", 2000));

        CartInvoicePrinter printer = new CartInvoicePrinter(cart);
        printer.printInvoice();

        dbPersistance sql = new SQLPersistance();
        dbPersistance mongo = new MongoDBPersistance();
        dbPersistance file = new FilePersistance();

        sql.save(cart);
        mongo.save(cart);
        file.save(cart);
    }
}
