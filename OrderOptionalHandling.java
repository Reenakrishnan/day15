
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class OrderOptionalHandling {

    static class Order {
        int orderId;
        String customerName;

        Order(int orderId, String customerName) {
            this.orderId = orderId;
            this.customerName = customerName;
        }

        public String toString() {
            return orderId + " - " + customerName;
        }
    }

    // Instead of returning null, return Optional
    static Optional<Order> findOrderById(
            List<Order> orders, int id) {

        return orders.stream()
                .filter(o -> o.orderId == id)
                .findFirst();
    }

    public static void main(String[] args) {

        List<Order> orders = new ArrayList<>();

        orders.add(new Order(101, "Arun"));
        orders.add(new Order(102, "Priya"));
        orders.add(new Order(103, "Rahul"));

        // Using map()
        String name = findOrderById(orders, 101)
                .map(o -> o.customerName)
                .orElse("Customer Not Found");

        System.out.println("Customer Name: " + name);

        // Using orElse()
        Order order1 = findOrderById(orders, 102)
                .orElse(new Order(0, "Default Customer"));

        System.out.println("orElse: " + order1);

        // Using orElseGet()
        Order order2 = findOrderById(orders, 104)
                .orElseGet(() ->
                    new Order(0, "Guest Customer"));

        System.out.println("orElseGet: " + order2);

        // Using orElseThrow()
        try {
            Order order3 = findOrderById(orders, 105)
                    .orElseThrow(() ->
                        new IllegalArgumentException(
                            "Order Not Found"));

            System.out.println(order3);

        } catch (IllegalArgumentException e) {
            System.out.println("orElseThrow: " + e.getMessage());
        }

        // Before and after null handling

        // Before:
        // Order oldOrder = null;

        // After:
        Optional<Order> newOrder =
                findOrderById(orders, 101);

        System.out.println("Order Present: "
                + newOrder.isPresent());
    }
}
