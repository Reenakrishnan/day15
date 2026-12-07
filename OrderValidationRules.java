
import java.time.LocalDate;
import java.util.function.Predicate;

public class OrderValidationRules {

    static class Order {
        int orderId;
        double amount;
        String pincode;
        boolean stockAvailable;
        LocalDate couponExpiry;
        String paymentMode;

        Order(int orderId, double amount, String pincode,
              boolean stockAvailable, LocalDate couponExpiry,
              String paymentMode) {

            this.orderId = orderId;
            this.amount = amount;
            this.pincode = pincode;
            this.stockAvailable = stockAvailable;
            this.couponExpiry = couponExpiry;
            this.paymentMode = paymentMode;
        }
    }

    public static void main(String[] args) {

        // Five validation rules using Predicate

        Predicate<Order> validAmount =
                o -> o.amount > 0;

        Predicate<Order> validPincode =
                o -> o.pincode.matches("\\d{6}");

        Predicate<Order> stockAvailable =
                o -> o.stockAvailable;

        Predicate<Order> couponNotExpired =
                o -> !o.couponExpiry.isBefore(LocalDate.now());

        Predicate<Order> paymentAllowed =
                o -> o.paymentMode.equals("UPI")
                  || o.paymentMode.equals("CARD");

        // Combining predicates using and()
        Predicate<Order> validOrder =
                validAmount
                .and(validPincode)
                .and(stockAvailable)
                .and(couponNotExpired)
                .and(paymentAllowed);

        // Demonstrating or()
        Predicate<Order> digitalPayment =
                o -> o.paymentMode.equals("UPI");

        Predicate<Order> cardPayment =
                o -> o.paymentMode.equals("CARD");

        Predicate<Order> allowedPayment =
                digitalPayment.or(cardPayment);

        // Demonstrating negate()
        Predicate<Order> expiredCoupon =
                o -> o.couponExpiry.isBefore(LocalDate.now());

        Predicate<Order> notExpiredCoupon =
                expiredCoupon.negate();

        // Creating 10 orders
        Order[] orders = {
            new Order(101, 2000, "600001", true,
                    LocalDate.now().plusDays(5), "UPI"),

            new Order(102, 1500, "600002", true,
                    LocalDate.now().plusDays(3), "CARD"),

            new Order(103, -500, "600003", true,
                    LocalDate.now().plusDays(5), "UPI"),

            new Order(104, 1000, "123", true,
                    LocalDate.now().plusDays(5), "CARD"),

            new Order(105, 2500, "600005", false,
                    LocalDate.now().plusDays(5), "UPI"),

            new Order(106, 3000, "600006", true,
                    LocalDate.now().minusDays(2), "CARD"),

            new Order(107, 1200, "600007", true,
                    LocalDate.now().plusDays(5), "CASH"),

            new Order(108, 1800, "600008", true,
                    LocalDate.now().plusDays(4), "UPI"),

            new Order(109, 2200, "600009", true,
                    LocalDate.now().plusDays(6), "CARD"),

            new Order(110, 900, "600010", true,
                    LocalDate.now().plusDays(7), "UPI")
        };

        System.out.println("Valid Orders:");

        // Applying stream filter
        java.util.Arrays.stream(orders)
                .filter(validOrder)
                .forEach(o ->
                    System.out.println("Order ID: " + o.orderId)
                );

        System.out.println("\nPayment 107 Allowed: "
                + allowedPayment.test(orders[6]));

        System.out.println("Coupon 101 Not Expired: "
                + notExpiredCoupon.test(orders[0]));
    }
}
