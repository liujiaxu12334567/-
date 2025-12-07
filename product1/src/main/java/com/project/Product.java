package com.project;

import java.util.Random;

public class Product {
    private int productId; // 主关键字 (商品ID)
    private String name;
    private String category;
    private double price;
    private int stock; // 库存
    private String brand; // 品牌

    public Product(int productId, String name, String category, double price, int stock, String brand) {
        this.productId = productId;
        this.name = name;
        this.category = category;
        this.price = price;
        this.stock = stock;
        this.brand = brand;
    }

    public int getProductId() { return productId; }
    public String getName() { return name; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }
    public String getBrand() { return brand; }

    public void setProductId(int productId) { this.productId = productId; }
    public void setName(String name) { this.name = name; }
    public void setCategory(String category) { this.category = category; }
    public void setPrice(double price) { this.price = price; }
    public void setStock(int stock) { this.stock = stock; }
    public void setBrand(String brand) { this.brand = brand; }

    public static Product random(Random rnd) {
        int id = rnd.nextInt(900000) + 100000; // 100000-999999
        String[] categories = {"电子产品", "服装", "食品", "图书", "家居", "运动"};
        String category = categories[rnd.nextInt(categories.length)];
        String[] brands = {"华为", "小米", "苹果", "三星", "索尼", "耐克", "阿迪达斯"};
        String brand = brands[rnd.nextInt(brands.length)];
        String[] prefixes = {"智能", "经典", "豪华", "简约", "时尚", "专业"};
        String[] suffixes = {"手机", "电脑", "耳机", "音响", "鞋子", "衣服", "水杯", "背包"};
        String name = prefixes[rnd.nextInt(prefixes.length)] + suffixes[rnd.nextInt(suffixes.length)];
        double price = 50.0 + rnd.nextDouble() * 950.0; // 50-1000元
        int stock = rnd.nextInt(500) + 1; // 1-500
        return new Product(id, name, category, Math.round(price * 100.0) / 100.0, stock, brand);
    }

    @Override
    public String toString() {
        return String.format("Product{id=%d, name='%s', category='%s', price=%.2f, stock=%d, brand='%s'}",
                productId, name, category, price, stock, brand);
    }
}
