
package fp;

import java.util.*;
import java.util.function.*;

public class FunctionalDemo {

    @FunctionalInterface
    interface Calculator {
        int calculate(int a, int b);
    }

    public static void main(String[] args) {

        Calculator addition = (a, b) -> a + b;

        System.out.println("Addition: "
                + addition.calculate(10, 20));

        int discount = 10;

        Function<Double, Double> applyDiscount =
                price -> price - (price * discount / 100);

        System.out.println("Discounted Price: "
                + applyDiscount.apply(1000.0));

        Function<String, Integer> stringLength =
                String::length;

        System.out.println("String Length: "
                + stringLength.apply("Java"));

        Consumer<String> printer =
                System.out::println;

        printer.accept("Hello from method reference");

        List<String> names =
                Arrays.asList("yoki", "java", "spring");

        names.stream()
                .map(String::toUpperCase)
                .forEach(System.out::println);

        Supplier<ArrayList<String>> listSupplier =
                ArrayList::new;

        List<String> newList = listSupplier.get();

        newList.add("Functional Programming");

        System.out.println(newList);

        Predicate<Integer> isPositive =
                n -> n > 0;

        Predicate<Integer> isEven =
                n -> n % 2 == 0;

        System.out.println("Positive and even: "
                + isPositive.and(isEven).test(8));

        System.out.println("Either positive or even: "
                + isPositive.or(isEven).test(-4));

        System.out.println("Not positive: "
                + isPositive.negate().test(-5));

        Function<Integer, Integer> multiplyByTwo =
                n -> n * 2;

        Function<Integer, Integer> addFive =
                n -> n + 5;

        System.out.println("andThen result: "
                + multiplyByTwo.andThen(addFive).apply(10));

        System.out.println("compose result: "
                + multiplyByTwo.compose(addFive).apply(10));

        List<Product> products = Arrays.asList(
                new Product(1, "Laptop", "Electronics",
                        55000, true),

                new Product(2, "Mouse", "Electronics",
                        800, true),

                new Product(3, "Chair", "Furniture",
                        2500, true),

                new Product(4, "Keyboard", "Electronics",
                        1500, false),

                new Product(5, "Table", "Furniture",
                        4000, true)
        );

        FilterEngine engine = new FilterEngine(products);

        System.out.println("\nAll Products:");
        engine.displayProducts();

        System.out.println("\nFiltered Products:");
        engine.filterProducts(2000, "Electronics")
                .forEach(System.out::println);

        System.out.println("\nProduct Names:");
        engine.getProductNames()
                .forEach(System.out::println);

        System.out.println("\nDefault Product:");
        System.out.println(engine.getDefaultProduct());
    }
}
