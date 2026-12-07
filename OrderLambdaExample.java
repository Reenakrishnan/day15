
public class OrderLambdaExample {

    // Functional interface
    interface OrderNotification {
        void sendMessage(String message);
    }

    public static void main(String[] args) {

        // Effectively final variable
        String storeName = "Online Shopping Store";

        // Anonymous inner class
        OrderNotification notification1 =
                new OrderNotification() {

            @Override
            public void sendMessage(String message) {
                System.out.println(
                    storeName + ": " + message);
            }
        };

        notification1.sendMessage(
                "Your order has been placed");

        // Rewriting using Lambda Expression
        OrderNotification notification2 =
                message -> System.out.println(
                    storeName + ": " + message);

        notification2.sendMessage(
                "Your order has been shipped");
    }
}
