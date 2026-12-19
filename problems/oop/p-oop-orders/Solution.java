class Order {
    // TODO: private 欄位

    Order(String orderId, double amount) {
        // TODO
    }

    double getAmount() {
        return 0;
    }

    String getOrderId() {
        return "";
    }

    void process() {
        // TODO
    }

    protected void printReceipt() {
        // TODO
    }
}

class RestaurantOrder extends Order {
    // TODO

    RestaurantOrder(String orderId, double amount, String restaurantName) {
        super(orderId, amount);
        // TODO
    }

    @Override
    void process() {
        // TODO
    }
}

class GroceryOrder extends Order {
    // TODO

    GroceryOrder(String orderId, double amount, String storeName) {
        super(orderId, amount);
        // TODO
    }

    @Override
    void process() {
        // TODO
    }
}

class DiscountHelper {
    private DiscountHelper() {}

    static double applyDiscount(double amount, double percent) {
        return 0;
    }

    static double applyDiscount(double amount, int discountAmount) {
        return 0;
    }
}
