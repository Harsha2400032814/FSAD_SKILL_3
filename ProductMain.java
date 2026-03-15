import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class ProductMain {

    public static void main(String[] args) {

        ArrayList<Product> products = new ArrayList<>();

        products.add(new Product(1, "Laptop", 50000));
        products.add(new Product(2, "Phone", 20000));
        products.add(new Product(3, "Tablet", 30000));

        System.out.println("Products List:");

        for(Product p : products) {
            p.display();
        }

        System.out.println("\nSorted by Price:");

        Collections.sort(products, Comparator.comparingDouble(p -> p.price));

        for(Product p : products) {
            p.display();
        }
    }
}