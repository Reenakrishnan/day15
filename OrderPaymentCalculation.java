
import java.util.function.Function;
import java.util.function.BiFunction;
import java.util.function.UnaryOperator;

public class OrderPaymentCalculation {

    static class Order {
        double price;
        int quantity;

        Order(double price, int quantity) {
            this.price = price;
            this.quantity = quantity;
        }
    }

    public static void main(String[] args) {

        Order order = new Order(1000, 2);

        // Function: Calculate total order amount
        Function<Order, Double> calculateAmount =
                o -> o.price * o.quantity;

        double amount = calculateAmount.apply(order);

        // BiFunction: Calculate tax
        BiFunction<Double, Double, Double> calculateTax =
                (total, rate) -> total * rate / 100;

        double tax = calculateTax.apply(amount, 18.0);

        // UnaryOperator: Apply 10% discount
        UnaryOperator<Double> applyDiscount =
                total -> total * 0.90;

        double finalAmount = applyDiscount.apply(amount + tax);

        System.out.println("Order Amount: " + amount);
        System.out.println("Tax (18%): " + tax);
        System.out.println("Final Payable Amount: " + finalAmount);
    }
}
