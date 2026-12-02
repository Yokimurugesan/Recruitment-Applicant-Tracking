
package optional;

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Optional;

public class SubscriptionCalculator {

    static class Subscription {
        private int id;
        private String customerName;
        private LocalDate startDate;
        private LocalDate expiryDate;

        public Subscription(int id, String customerName,
                            LocalDate startDate, LocalDate expiryDate) {
            this.id = id;
            this.customerName = customerName;
            this.startDate = startDate;
            this.expiryDate = expiryDate;
        }

        public int getId() {
            return id;
        }

        public String getCustomerName() {
            return customerName;
        }

        public LocalDate getStartDate() {
            return startDate;
        }

        public LocalDate getExpiryDate() {
            return expiryDate;
        }
    }

    static class SubscriptionNotFoundException extends RuntimeException {
        public SubscriptionNotFoundException(String message) {
            super(message);
        }
    }

    static class SubscriptionRepository {

        public Optional<Subscription> findById(int id) {

            if (id == 101) {
                LocalDate startDate = LocalDate.now().minusMonths(1);
                LocalDate expiryDate = LocalDate.now().plusDays(15);

                return Optional.of(new Subscription(
                        101,
                        "Arun",
                        startDate,
                        expiryDate
                ));
            }

            return Optional.empty();
        }
    }

    public static void main(String[] args) {

        System.out.println("===== OPTIONAL DEMONSTRATION =====");

        // 1. Optional.of()
        Optional<String> name = Optional.of("Arun");
        System.out.println("Optional.of(): " + name.get());

        // 2. Optional.ofNullable()
        String nullableName = null;
        Optional<String> safeName = Optional.ofNullable(nullableName);
        System.out.println("Optional.ofNullable(): "
                + safeName.orElse("Guest"));

        // 3. Optional.empty()
        Optional<String> emptyValue = Optional.empty();
        System.out.println("Optional.empty(): "
                + emptyValue.orElse("No value"));

        // 4. map()
        Optional<String> upperName = name.map(String::toUpperCase);
        System.out.println("map(): " + upperName.orElse("Unknown"));

        // 5. flatMap()
        Optional<String> flatMappedName =
                name.flatMap(value -> Optional.of(value.toLowerCase()));

        System.out.println("flatMap(): "
                + flatMappedName.orElse("Unknown"));

        // 6. orElse()
        System.out.println("orElse(): "
                + safeName.orElse("Default Name"));

        // 7. orElseGet()
        System.out.println("orElseGet(): "
                + safeName.orElseGet(() -> "Generated Name"));

        // 8. orElseThrow()
        String requiredName = name.orElseThrow(
                () -> new IllegalArgumentException("Name is missing")
        );

        System.out.println("orElseThrow(): " + requiredName);

        System.out.println("\n===== SUBSCRIPTION LOOKUP =====");

        SubscriptionRepository repository =
                new SubscriptionRepository();

        Subscription subscription = repository.findById(101)
                .orElseThrow(() ->
                        new SubscriptionNotFoundException(
                                "Subscription not found"
                        )
                );

        System.out.println("Customer: "
                + subscription.getCustomerName());

        System.out.println("Subscription ID: "
                + subscription.getId());

        System.out.println("Start date: "
                + subscription.getStartDate());

        System.out.println("Expiry date: "
                + subscription.getExpiryDate());

        System.out.println("\n===== DATE AND TIME API =====");

        // LocalDate
        LocalDate today = LocalDate.now();
        System.out.println("Today's date: " + today);

        // LocalDateTime
        LocalDateTime currentDateTime = LocalDateTime.now();
        System.out.println("Current date and time: "
                + currentDateTime);

        // Days remaining
        long daysRemaining = ChronoUnit.DAYS.between(
                today,
                subscription.getExpiryDate()
        );

        System.out.println("Days remaining: " + daysRemaining);

        // Grace period
        LocalDate gracePeriodEnd =
                subscription.getExpiryDate().plusDays(7);

        System.out.println("Grace period ends: " + gracePeriodEnd);

        // Period: difference between subscription start and expiry
        Period subscriptionPeriod = Period.between(
                subscription.getStartDate(),
                subscription.getExpiryDate()
        );

        System.out.println("Subscription period: "
                + subscriptionPeriod.getMonths() + " months and "
                + subscriptionPeriod.getDays() + " days");

        // Duration
        LocalDateTime startTime = LocalDateTime.now();
        LocalDateTime endTime = startTime.plusHours(5).plusMinutes(30);

        Duration duration = Duration.between(startTime, endTime);

        System.out.println("Duration in hours: "
                + duration.toHours());

        // DateTimeFormatter
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy");

        System.out.println("Formatted expiry date: "
                + subscription.getExpiryDate().format(formatter));

        // ZonedDateTime
        ZonedDateTime indiaTime =
                ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));

        ZonedDateTime utcTime =
                indiaTime.withZoneSameInstant(ZoneId.of("UTC"));

        System.out.println("India time: " + indiaTime);
        System.out.println("UTC time: " + utcTime);

        System.out.println("\nAll demonstrations completed.");
    }
}
