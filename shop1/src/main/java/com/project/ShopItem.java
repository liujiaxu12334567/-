package com.project;

import java.util.Random;

public class ShopItem {
    private int itemId; // 主关键字
    private String name;
    private String category;
    private String brand;
    private double price;
    private int stock;

    public ShopItem(int itemId, String name, String category, String brand, double price, int stock) {
        this.itemId = itemId;
        this.name = name;
        this.category = category;
        this.brand = brand;
        this.price = price;
        this.stock = stock;
    }

    public int getItemId() { return itemId; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public String getBrand() { return brand; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }

    public static ShopItem random(Random rnd) {
        int id = rnd.nextInt(9000) + 1000;
        String[] categories = {"电子产品", "服装", "食品", "日用品", "图书", "玩具", "运动器材", "家居"};
        String category = categories[rnd.nextInt(categories.length)];
        String[] names = {"商品A", "商品B", "商品C", "商品D", "商品E", "商品F", "商品G", "商品H"};
        String name = names[rnd.nextInt(names.length)] + rnd.nextInt(100);
        String[] brands = {"品牌甲", "品牌乙", "品牌丙", "品牌丁", "品牌戊", "品牌己"};
        String brand = brands[rnd.nextInt(brands.length)];
        double price = 10 + rnd.nextDouble() * 990;
        int stock = rnd.nextInt(500) + 10;
        return new ShopItem(id, name, category, brand, Math.round(price * 100.0) / 100.0, stock);
    }

    @Override
    public String toString() {
        return String.format("ShopItem{id=%d, name='%s', category='%s', brand='%s', price=%.2f, stock=%d}",
                itemId, name, category, brand, price, stock);
    }
}
