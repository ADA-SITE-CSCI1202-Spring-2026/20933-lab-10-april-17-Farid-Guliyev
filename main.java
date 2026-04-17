import java.util.*;
import java.util.function.Predicate;

public class main {
    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();

        products.add(new Product("Shoes", 40, true));
        products.add(new Product("Jacket", 80, true));
        products.add(new Product("Hat", 20, false));
        products.add(new Product("T-shirt", 25, true));
        products.add(new Product("Bag", 60, false));

        // Predicate
        Predicate<Product> isAffordable = p -> p.price < 50 && p.inStock;

        // Remove unwanted products
        products.removeIf(p -> !isAffordable.test(p));

        // Print result
        products.forEach(System.out::println);
    }
}