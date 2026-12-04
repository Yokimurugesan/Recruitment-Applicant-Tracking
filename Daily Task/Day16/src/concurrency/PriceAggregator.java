
package concurrency;

import java.util.concurrent.Callable;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class PriceAggregator {

    // Simulate fetching price from a supplier
    public static double fetchPrice(String supplier)
            throws InterruptedException {

        System.out.println(supplier + " fetching price...");

        Thread.sleep(1500);

        double price = switch (supplier) {
            case "Supplier A" -> 1000.0;
            case "Supplier B" -> 950.0;
            case "Supplier C" -> 1050.0;
            default -> 0.0;
        };

        System.out.println(supplier + " price: Rs." + price);

        return price;
    }

    // 1. Sequential execution
    public static void sequentialExecution() throws Exception {

        long startTime = System.currentTimeMillis();

        double priceA = fetchPrice("Supplier A");
        double priceB = fetchPrice("Supplier B");
        double priceC = fetchPrice("Supplier C");

        double total = priceA + priceB + priceC;

        long endTime = System.currentTimeMillis();

        System.out.println("Sequential total: Rs." + total);
        System.out.println("Sequential time: "
                + (endTime - startTime) + " ms");
    }

    // 2. ExecutorService and Callable
    public static void executorExecution() throws Exception {

        ExecutorService executor = Executors.newFixedThreadPool(3);

        long startTime = System.currentTimeMillis();

        Callable<Double> taskA =
                () -> fetchPrice("Supplier A");

        Callable<Double> taskB =
                () -> fetchPrice("Supplier B");

        Callable<Double> taskC =
                () -> fetchPrice("Supplier C");

        Future<Double> futureA = executor.submit(taskA);
        Future<Double> futureB = executor.submit(taskB);
        Future<Double> futureC = executor.submit(taskC);

        double priceA = futureA.get();
        double priceB = futureB.get();
        double priceC = futureC.get();

        double total = priceA + priceB + priceC;

        long endTime = System.currentTimeMillis();

        System.out.println("\nExecutorService total: Rs." + total);
        System.out.println("ExecutorService time: "
                + (endTime - startTime) + " ms");

        executor.shutdown();
    }

    // Helper method for asynchronous price fetching
    public static CompletableFuture<Double> fetchPriceAsync(
            String supplier) {

        return CompletableFuture.supplyAsync(() -> {
            try {
                return fetchPrice(supplier);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException(e);
            }
        });
    }

    // 3. CompletableFuture with allOf()
    public static void completableFutureExecution() {

        long startTime = System.currentTimeMillis();

        CompletableFuture<Double> futureA =
                fetchPriceAsync("Supplier A");

        CompletableFuture<Double> futureB =
                fetchPriceAsync("Supplier B");

        CompletableFuture<Double> futureC =
                fetchPriceAsync("Supplier C");

        CompletableFuture<Void> allFutures =
                CompletableFuture.allOf(
                        futureA, futureB, futureC);

        allFutures.thenRun(() -> {

            double priceA = futureA.join();
            double priceB = futureB.join();
            double priceC = futureC.join();

            double total = priceA + priceB + priceC;

            System.out.println("\nCompletableFuture total: Rs."
                    + total);

            long endTime = System.currentTimeMillis();

            System.out.println("CompletableFuture time: "
                    + (endTime - startTime) + " ms");

        }).join();
    }

    // 4. thenApply() - Transform a result
    public static void thenApplyExample() {

        CompletableFuture<Double> future =
                fetchPriceAsync("Supplier A");

        CompletableFuture<String> result =
                future.thenApply(price ->
                        "Price with 10% discount: Rs."
                                + (price * 0.90));

        System.out.println("\n" + result.join());
    }

    // 5. thenCombine() - Combine two asynchronous results
    public static void thenCombineExample() {

        CompletableFuture<Double> futureA =
                fetchPriceAsync("Supplier A");

        CompletableFuture<Double> futureB =
                fetchPriceAsync("Supplier B");

        CompletableFuture<Double> combined =
                futureA.thenCombine(futureB,
                        (priceA, priceB) -> priceA + priceB);

        System.out.println("\nCombined price of A and B: Rs."
                + combined.join());
    }

    // 6. exceptionally() - Handle supplier failure
    public static void exceptionHandlingExample() {

        CompletableFuture<Double> failedSupplier =
                CompletableFuture.supplyAsync(() -> {

                    System.out.println(
                            "\nSupplier C fetching price...");

                    throw new RuntimeException(
                            "Supplier C is unavailable");
                });

        CompletableFuture<Double> handledResult =
                failedSupplier.exceptionally(error -> {

                    System.out.println(
                            "Error handled: " + error.getMessage());

                    return 0.0;
                });

        System.out.println("Fallback price: Rs."
                + handledResult.join());
    }

    public static void main(String[] args) throws Exception {

        System.out.println("===== SEQUENTIAL EXECUTION =====");
        sequentialExecution();

        System.out.println("\n===== EXECUTOR SERVICE EXECUTION =====");
        executorExecution();

        System.out.println("\n===== COMPLETABLE FUTURE EXECUTION =====");
        completableFutureExecution();

        System.out.println("\n===== THEN APPLY EXAMPLE =====");
        thenApplyExample();

        System.out.println("\n===== THEN COMBINE EXAMPLE =====");
        thenCombineExample();

        System.out.println("\n===== EXCEPTIONALLY EXAMPLE =====");
        exceptionHandlingExample();
    }
}
