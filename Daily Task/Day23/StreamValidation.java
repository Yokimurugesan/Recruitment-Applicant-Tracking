import java.util.List;

public class StreamValidation {
    record Order(String category, double amount, String status) {}

    public static void main(String[] args) {
        List<Order> orders = List.of(
            new Order("Electronics", 1200, "COMPLETED"),
            new Order("Books", 500, "COMPLETED"),
            new Order("Electronics", 800, "PENDING"),
            new Order("Clothing", 1500, "COMPLETED"),
            new Order("Books", 700, "COMPLETED"),
            new Order("Electronics", 1000, "COMPLETED")
        );

        long completed = orders.stream()
            .filter(o -> o.status().equals("COMPLETED"))
            .count();

        double revenue = orders.stream()
            .filter(o -> o.status().equals("COMPLETED"))
            .mapToDouble(Order::amount)
            .sum();

        System.out.println("Total orders: " + orders.size());
        System.out.println("Completed orders: " + completed);
        System.out.println("Completed revenue: " + revenue);
    }
}
