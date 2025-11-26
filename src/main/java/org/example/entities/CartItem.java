package org;

import java.util.Objects;

public class CartItem {
    private final Product product;
    private int quantity;

    public CartItem(Product product, int quantity) {
        this.product = Objects.requireNonNull(product);
        if (quantity < 1) throw new IllegalArgumentException("quantity must be >= 1");
        this.quantity = quantity;
    }

    public CartItem() {
        this.product = null;
        this.quantity = 0;
    }

    public Product getProduct() {
        return product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void increaseQuantity(int delta){
        if(delta < 1) throw new IllegalArgumentException("Delta must be >= 1");
        this.quantity += delta;
    }

    public void decreaseQuantity(int delta){
        if(delta<1 || delta > quantity) throw new IllegalArgumentException("Invalid Delta");
        this.quantity -= delta;
    }

    public double getTotalPrice(){
        return product.getPrice()*quantity;
    }

    @Override
    public String toString() {
        return "CartItem{" + "product=" + product + ", quantity=" + quantity + '}';
    }
}
