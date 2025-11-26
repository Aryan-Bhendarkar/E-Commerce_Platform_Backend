package org.example.cart;


import org.example.entities.CartItem;
import org.example.entities.Category;
import org.example.entities.Product;

import java.util.List;
import java.util.Map;

public class CartDemo {
    public static void main(String[] args) {

        // Sample categories
        Category c1 = new Category("c1", "Electronics");
        Category c2 = new Category("c2", "Grocery");

        // Sample products
        Product p1 = new Product("p1", "Laptop", c1, 1200);
        Product p2 = new Product("p2", "Milk", c2, 60);
        Product p3 = new Product("p3", "Mouse", c1, 50);
        Product p4 = new Product("p4", "Rice", c2, 500);

        // Create cart
        Cart cart = new Cart();
        cart.addItem(new CartItem(p1, 1));
        cart.addItem(new CartItem(p2, 3));
        cart.addItem(new CartItem(p3, 2));
        cart.addItem(new CartItem(p4, 1));

        CartService service = new CartService();

        // 1) Total price
        System.out.println("Total: " + service.getTotalPrice(cart));

        // 2) Items with quantity >= 2
        List<CartItem> filtered = service.getItemsWithMinQuantity(cart, 2);
        System.out.println("Items with qty >= 2: " + filtered);

        // 3) Group by category
        Map<String, List<CartItem>> grouped = service.groupByCategory(cart);
        System.out.println("Group by category: " + grouped);
    }
}
