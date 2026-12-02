
package fp;

import java.util.*;
import java.util.function.*;
import java.util.stream.Collectors;

public class FilterEngine {

    private final List<Product> products;

    public FilterEngine(List<Product> products) {
        this.products = products;
    }

    
    public List<Product> filterProducts(
            double maxPrice, String category) {

        Predicate<Product> priceCheck =
                p -> p.getPrice() <= maxPrice;

        Predicate<Product> categoryCheck =
                p -> p.getCategory().equalsIgnoreCase(category);

        Predicate<Product> stockCheck =
                Product::isInStock;

        Predicate<Product> combinedFilter =
                priceCheck.and(categoryCheck).and(stockCheck);

        return products.stream()
                .filter(combinedFilter)
                .collect(Collectors.toList());
    }

    
    public List<String> getProductNames() {

        Function<Product, String> getName =
                Product::getName;

        Function<String, String> uppercase =
                String::toUpperCase;

        return products.stream()
                .map(getName.andThen(uppercase))
                .collect(Collectors.toList());
    }

    
    public void displayProducts() {

        Consumer<Product> printer =
                System.out::println;

        products.forEach(printer);
    }

  
    public Product getDefaultProduct() {

        Supplier<Product> defaultProduct =
                () -> new Product(
                        0, "Default Product",
                        "General", 0, false
                );

        return defaultProduct.get();
    }
}
