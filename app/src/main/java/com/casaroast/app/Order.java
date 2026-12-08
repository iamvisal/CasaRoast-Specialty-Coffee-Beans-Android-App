package com.casaroast.app;

import java.io.Serializable;
import java.util.List;

public class Order implements Serializable {
    private final String orderId;
    private final List<CartManager.CartItem> items;
    private final String paymentMethod;
    private final String paymentStatus;
    private final String deliveryMethod;
    private final String addressOrPickup;
    private final double subtotal;
    private final double deliveryFee;
    private final double total;
    private final String date;

    public Order(String orderId, List<CartManager.CartItem> items, String paymentMethod, String paymentStatus, String deliveryMethod, String addressOrPickup, double subtotal, double deliveryFee, double total, String date) {
        this.orderId = orderId;
        this.items = items;
        this.paymentMethod = paymentMethod;
        this.paymentStatus = paymentStatus;
        this.deliveryMethod = deliveryMethod;
        this.addressOrPickup = addressOrPickup;
        this.subtotal = subtotal;
        this.deliveryFee = deliveryFee;
        this.total = total;
        this.date = date;
    }

    public String getOrderId() { return orderId; }
    public List<CartManager.CartItem> getItems() { return items; }
    public String getPaymentMethod() { return paymentMethod; }
    public String getPaymentStatus() { return paymentStatus; }
    public String getDeliveryMethod() { return deliveryMethod; }
    public String getAddressOrPickup() { return addressOrPickup; }
    public double getSubtotal() { return subtotal; }
    public double getDeliveryFee() { return deliveryFee; }
    public double getTotal() { return total; }
    public String getDate() { return date; }
}