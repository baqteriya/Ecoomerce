package com.ecommerce.dto;


import com.ecommerce.entity.Product;
import java.util.HashMap;
import java.util.Map;

public class Cart {
    private final Map<Long, CartItem> items = new HashMap<>();

    public void addItem(Product product) {
        CartItem item = items.get(product.getId());
        if (item != null) {
            item.setQuantity(item.getQuantity() + 1);
        } else {
            items.put(product.getId(), new CartItem(product));
        }
    }

    public void removeItem(Long productId) {
        items.remove(productId);
    }

    public double getTotal() {
        return items.values().stream()
                .mapToDouble(item -> item.getProduct().getPrice() * item.getQuantity())
                .sum();
    }

    // Getters
    public Map<Long, CartItem> getItems() {
        return items;
    }
}