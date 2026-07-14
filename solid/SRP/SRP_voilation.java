package solid.SRP;

import java.util.ArrayList;
import java.util.List;

class Product {
    public double price;
    public String name;

    public Product(double price, String name) {
        this.price = price;
        this.name = name;
    }
}

class ShoppingCart {
    private List<Product> products = new ArrayList<>();

    public void addProduct(Product p) {
        products.add(p);
    }

    public List<Product> getProducts() {
        return products;
    }

    public double CalcTotalPrice() {
        double total = 0;
        for (Product p : products)
            total += p.price;
        return total;
    }

    public void SavingToDB() {
        System.out.println("Saving shopping cart to database...");
    }

    public void printInvoice() {
        System.out.println("Shopping Cart Invoice:");
        for (Product p : products) {
            System.out.println(p.name + " - Rs. " + p.price);
        }
        System.out.println("Total Rs. " + CalcTotalPrice());
    }
};

class SRP_Voilation {
    public static void main(String[] args) {
        ShoppingCart sc = new ShoppingCart();

        sc.addProduct(new Product(50000, "HP Laptop"));
        sc.addProduct(new Product(2000, "Mouse"));

        sc.SavingToDB();
        sc.printInvoice();
    }
}