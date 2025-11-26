package org;

import java.util.Objects;

public class Product {
    private final String id;
    private final String name;
    private double price;
    private final Category category;

    public Product(String id, String name, Category category, double price) {
        this.id = Objects.requireNonNull(id, "id");
        this.name = Objects.requireNonNull(name, "name");
        this.category = Objects.requireNonNull(category, "category");
        setPrice(price);
    }

    public Product() {
        this.id = null; this.name = null; this.category = null;
    }

    //    Getter
    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public Category getCategory() {
        return category;
    }

    public void setPrice(double price) {
        if(Double.isNaN(price) || price < 0) throw new IllegalArgumentException("Invalid price");
        this.price = price;
    }

    public void applyDiscount(double percent){
        if(Double.isNaN(percent) || percent > 80 || percent < 0) throw  new IllegalArgumentException("Invalid Discount");
        this.price = ((100 - percent) * this.price)/100;
    }

    @Override
    public String toString(){
        return "Product{" + "id='" + id + '\'' + ", name='" + name + '\'' + ", price=" + price + ", category=" + category + '}';
    }
}
