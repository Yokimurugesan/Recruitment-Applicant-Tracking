
package streams;

import java.util.*;
import java.util.stream.Collectors;

public class SalesAnalytics {

    enum Status {
        DELIVERED, PENDING, CANCELLED
    }

    static class Order {
        private int orderId;
        private String customer;
        private String category;
        private List<String> products;
        private double total;
        private Status status;

        public Order(int orderId, String customer,
                     String category, List<String> products,
                     double total, Status status) {
            this.orderId = orderId;
            this.customer = customer;
            this.category = category;
            this.products = products;
            this.total = total;
            this.status = status;
        }

        public int getOrderId() {
            return orderId;
        }

        public String getCustomer() {
            return customer;
        }

        public String getCategory() {
            return category;
        }

        public List<String> getProducts() {
            return products;
        }

        public double getTotal() {
            return total;
        }

        public Status getStatus() {
            return status;
        }

        public boolean isDelivered() {
            return status == Status.DELIVERED;
        }
    }

    public static void main(String[] args) {

        List<Order> orders = createOrders();

        System.out.println("Total Orders: " + orders.size());

        System.out.println("\n1. Revenue by Category");

        Map<String, Double> revenueByCategory =
                orders.stream().collect(
                        Collectors.groupingBy(
                                Order::getCategory,
                                Collectors.summingDouble(Order::getTotal)
                        )
                );

        revenueByCategory.forEach(
                (category, revenue) ->
                        System.out.println(category + ": Rs." + revenue)
        );

        System.out.println("\n2. Top 3 Customers by Spending");

        Map<String, Double> customerSpending =
                orders.stream().collect(
                        Collectors.groupingBy(
                                Order::getCustomer,
                                Collectors.summingDouble(Order::getTotal)
                        )
                );

        customerSpending.entrySet().stream()
                .sorted(Map.Entry.<String, Double>comparingByValue()
                        .reversed())
                .limit(3)
                .forEach(System.out::println);

        System.out.println("\n3. Orders Partitioned by Delivery Status");

        Map<Boolean, List<Order>> partitionedOrders =
                orders.stream().collect(
                        Collectors.partitioningBy(Order::isDelivered)
                );

        System.out.println("Delivered: "
                + partitionedOrders.get(true).size());

        System.out.println("Not Delivered: "
                + partitionedOrders.get(false).size());

        System.out.println("\n4. Average Basket Size");

        double averageBasketSize =
                orders.stream()
                        .mapToInt(order -> order.getProducts().size())
                        .average()
                        .orElse(0);

        System.out.println(averageBasketSize);

        System.out.println("\n5. Unique Product List");

        String productList =
                orders.stream()
                        .flatMap(order -> order.getProducts().stream())
                        .distinct()
                        .collect(Collectors.joining(", "));

        System.out.println(productList);

        System.out.println("\n6. Stream Operations");

        orders.stream()
                .filter(order -> order.getTotal() > 5000)
                .map(Order::getCustomer)
                .distinct()
                .sorted()
                .limit(5)
                .forEach(System.out::println);

        long deliveredCount =
                orders.stream()
                        .filter(Order::isDelivered)
                        .count();

        System.out.println("Delivered count: " + deliveredCount);

        boolean hasHighValueOrder =
                orders.stream()
                        .anyMatch(order -> order.getTotal() > 7000);

        System.out.println("Has order above Rs.7000: "
                + hasHighValueOrder);

        double totalRevenue =
                orders.stream()
                        .map(Order::getTotal)
                        .reduce(0.0, Double::sum);

        System.out.println("Total Revenue: Rs." + totalRevenue);

        System.out.println("\n7. Collectors Demonstration");

        Map<Status, List<Order>> ordersByStatus =
                orders.stream().collect(
                        Collectors.groupingBy(Order::getStatus)
                );

        ordersByStatus.forEach(
                (status, list) ->
                        System.out.println(status + ": " + list.size())
        );

        Map<Boolean, List<Order>> expensiveOrders =
                orders.stream().collect(
                        Collectors.partitioningBy(
                                order -> order.getTotal() > 5000
                        )
                );

        System.out.println("Orders above Rs.5000: "
                + expensiveOrders.get(true).size());

        Map<Integer, Double> orderMap =
                orders.stream().collect(
                        Collectors.toMap(
                                Order::getOrderId,
                                Order::getTotal
                        )
                );

        System.out.println("Order map size: " + orderMap.size());

        String customers =
                orders.stream()
                        .map(Order::getCustomer)
                        .distinct()
                        .collect(Collectors.joining(", "));

        System.out.println("Customers: " + customers);

        DoubleSummaryStatistics statistics =
                orders.stream()
                        .collect(Collectors.summarizingDouble(
                                Order::getTotal
                        ));

        System.out.println("Sales Summary: " + statistics);

        System.out.println("\n8. Stream Laziness");

        var lazyStream = orders.stream()
                .filter(order -> order.getTotal() > 9000);

        System.out.println(
                "Stream created. No filtering has happened yet."
        );

        long matchingOrders = lazyStream.count();

        System.out.println(
                "Filtering happens when count() is called."
        );

        System.out.println("Matching orders: " + matchingOrders);

        System.out.println("\n9. Sequential vs Parallel");

        long sequentialStart = System.nanoTime();

        long sequentialResult = orders.stream()
                .mapToLong(order -> heavyCalculation(order.getOrderId()))
                .sum();

        long sequentialTime = System.nanoTime() - sequentialStart;

        long parallelStart = System.nanoTime();

        long parallelResult = orders.parallelStream()
                .mapToLong(order -> heavyCalculation(order.getOrderId()))
                .sum();

        long parallelTime = System.nanoTime() - parallelStart;

        System.out.println("Sequential result: " + sequentialResult);
        System.out.println("Parallel result: " + parallelResult);

        System.out.println("Sequential time: "
                + sequentialTime / 1_000_000 + " ms");

        System.out.println("Parallel time: "
                + parallelTime / 1_000_000 + " ms");
    }

    private static List<Order> createOrders() {

        List<Order> orders = new ArrayList<>();

        String[] customers = {
                "Arun", "Bala", "Chitra", "Divya", "Ezhil",
                "Farhan", "Gokul", "Harini", "Ishan", "Jaya"
        };

        String[] categories = {
                "Electronics", "Furniture", "Clothing", "Books"
        };

        String[][] products = {
                {"Laptop", "Mouse", "Keyboard"},
                {"Chair", "Table", "Sofa"},
                {"Shirt", "Jeans", "Jacket"},
                {"Java Book", "SQL Book", "AI Book"}
        };

        Status[] statuses = Status.values();

        for (int i = 1; i <= 1000; i++) {

            int index = i % 4;

            List<String> productList = Arrays.asList(
                    products[index][0],
                    products[index][1]
            );

            double total = 1000 + (i % 10) * 750;

            orders.add(new Order(
                    i,
                    customers[i % customers.length],
                    categories[index],
                    productList,
                    total,
                    statuses[i % statuses.length]
            ));
        }

        return orders;
    }

    private static long heavyCalculation(int value) {

        long result = 0;

        for (int i = 0; i < 10000; i++) {
            result += (long) value * i;
        }

        return result;
    }
}
