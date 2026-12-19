class Order {
    private String orderId;
    private double amount;

    Order(String orderId, double amount) {
        this.orderId = orderId;
        this.amount = amount;
    }

    double getAmount() {
        return amount;
    }

    String getOrderId() {
        return orderId;
    }

    void process() {
        System.out.println("Processing generic order: " + orderId + ", amount: $" + amount);
    }

    protected void printReceipt() {
        System.out.println("Order " + orderId + " completed. Total: $" + amount);
    }
}

class RestaurantOrder extends Order {
    private String restaurantName;

    RestaurantOrder(String orderId, double amount, String restaurantName) {
        super(orderId, amount);
        this.restaurantName = restaurantName;
    }

    @Override
    void process() {
        System.out.println("Processing restaurant order: " + restaurantName + ", amount: $" + getAmount());
        printReceipt();
    }
}

class GroceryOrder extends Order {
    private String storeName;

    GroceryOrder(String orderId, double amount, String storeName) {
        super(orderId, amount);
        this.storeName = storeName;
    }

    @Override
    void process() {
        System.out.println("Processing grocery order at " + storeName + ", amount: $" + getAmount());
        printReceipt();
    }
}

class DiscountHelper {
    private DiscountHelper() {}

    static double applyDiscount(double amount, double percent) {
        return amount * (1 - percent / 100);
    }

    static double applyDiscount(double amount, int discountAmount) {
        return Math.max(0, amount - discountAmount);
    }
}
