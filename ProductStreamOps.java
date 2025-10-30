import java.util.*;
import java.util.stream.*;
import java.util.function.*;

class Product {
    String category;
    double price;

    Product(String category, double price) {
        this.category = category;
        this.price = price;
    }

    public String toString() {
        return category + " - " + price;
    }
}

public class ProductStreamOps {
    public static void main(String[] args) {
        List<Product> products = Arrays.asList(
            new Product("Electronics", 1200),
            new Product("Electronics", 800),
            new Product("Clothing", 1500),
            new Product("Clothing", 900),
            new Product("Groceries", 300)
        );

        System.out.println("Average Price by Category:");
        Map<String, Double> avgPrice = products.stream()
                .collect(Collectors.groupingBy(
                    p -> p.category,
                    Collectors.averagingDouble(p -> p.price)
                ));
        avgPrice.forEach((cat, avg) -> System.out.println(cat + " : " + avg));

        System.out.println("\nMost Expensive Product in Each Category:");
        Map<String, Optional<Product>> maxPrice = products.stream()
                .collect(Collectors.groupingBy(
                    p -> p.category,
                    Collectors.maxBy(Comparator.comparingDouble(p -> p.price))
                ));
        maxPrice.forEach((cat, prod) -> System.out.println(cat + " : " + prod.get()));
    }
}
