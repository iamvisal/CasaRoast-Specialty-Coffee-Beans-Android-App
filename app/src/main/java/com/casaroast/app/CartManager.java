package com.casaroast.app;

import java.util.ArrayList;
import java.util.List;

public class CartManager {
    private static CartManager instance;
    private final List<CartItem> cartItems;

    public static class CartItem {
        private final CoffeeProduct product;
        private final String grind;
        private final String weight;
        private int quantity;

        public CartItem(CoffeeProduct product, String grind, String weight, int quantity) {
            this.product = product;
            this.grind = grind;
            this.weight = weight;
            this.quantity = quantity;
        }

        public CoffeeProduct getProduct() { return product; }
        public String getGrind() { return grind; }
        public String getWeight() { return weight; }
        public int getQuantity() { return quantity; }
        public void setQuantity(int quantity) { this.quantity = quantity; }

        public double getTotalPrice() {
            try {
                double base = Double.parseDouble(product.getPrice().replace("$", ""));
                double multiplier = 1.0;
                if (weight.contains("500g")) multiplier = 1.8;
                else if (weight.contains("1kg")) multiplier = 3.2;
                return base * multiplier * quantity;
            } catch (Exception e) {
                return 10.0 * quantity;
            }
        }
    }

    private CartManager() {
        cartItems = new ArrayList<>();
    }

    public static synchronized CartManager getInstance() {
        if (instance == null) {
            instance = new CartManager();
        }
        return instance;
    }

    public List<CartItem> getCartItems() {
        return cartItems;
    }

    public void addItem(CoffeeProduct product, String grind, String weight, int quantity) {
        for (CartItem item : cartItems) {
            if (item.getProduct().getName().equals(product.getName()) &&
                    item.getGrind().equals(grind) &&
                    item.getWeight().equals(weight)) {
                item.setQuantity(item.getQuantity() + quantity);
                return;
            }
        }
        cartItems.add(new CartItem(product, grind, weight, quantity));
    }

    public void removeItem(int position) {
        if (position >= 0 && position < cartItems.size()) {
            cartItems.remove(position);
        }
    }

    public void updateQuantity(int position, int quantity) {
        if (position >= 0 && position < cartItems.size()) {
            if (quantity <= 0) {
                cartItems.remove(position);
            } else {
                cartItems.get(position).setQuantity(quantity);
            }
        }
    }

    public double getSubtotal() {
        double total = 0;
        for (CartItem item : cartItems) {
            total += item.getTotalPrice();
        }
        return total;
    }

    public int getTotalItemCount() {
        int count = 0;
        for (CartItem item : cartItems) {
            count += item.getQuantity();
        }
        return count;
    }
}