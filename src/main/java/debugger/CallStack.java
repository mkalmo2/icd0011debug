package debugger;

public class CallStack {

    public static void main(String[] args) {
        Order order = new Order();

        saveOrder(order);
    }

    private static void saveOrder(Order order) {
        if (order.id == null && order.number == null || order.number.isEmpty()) {
            fillMissingValuesAndSave(order);
        } else {
            saveToDatabase(order);
        }
    }

    private static void fillMissingValuesAndSave(Order order) {
        if (order.id == null) {
            order.id = generateId();
        }
        if (order.number == null) {
            order.number = generateOrderNumber();
        }

        saveToDatabase(order);
    }

    private static String generateOrderNumber() {
        return "1ABC";
    }

    private static String generateId() {
        return "1";
    }

    private static void saveToDatabase(Order order) {
        if (order.number == null || order.number.isEmpty()) {
            throw new IllegalArgumentException("id cannot be null or empty");
        }

        System.out.println("saving " + order);
    }

    private static class Order {
        String id;
        String number = "";

        @Override
        public String toString() {
            return "Order{" +
                    "id='" + id + '\'' +
                    ", number='" + number + '\'' +
                    '}';
        }
    }

}
