package com.casaroast.app;

public class OrderManager {
    private static OrderManager instance;
    private Order currentOrder;
    private int orderCounter = 2040;

    private OrderManager() {}

    public static synchronized OrderManager getInstance() {
        if (instance == null) {
            instance = new OrderManager();
        }
        return instance;
    }

    public Order createOrder(java.util.List<CartManager.CartItem> items, String paymentMethod, String deliveryMethod, String addressOrPickup, double subtotal, double deliveryFee) {
        String orderId = "OD-" + orderCounter++;
        String paymentStatus = paymentMethod.contains("Cash on Delivery") ? "PENDING" : "PAID";
        double total = subtotal + deliveryFee;
        String date = android.text.format.DateFormat.format("yyyy-MM-dd HH:mm", new java.util.Date()).toString();

        currentOrder = new Order(orderId, items, paymentMethod, paymentStatus, deliveryMethod, addressOrPickup, subtotal, deliveryFee, total, date);
        return currentOrder;
    }

    public Order getCurrentOrder() {
        return currentOrder;
    }
}