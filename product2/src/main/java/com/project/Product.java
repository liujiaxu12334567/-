package com.project;

import java.util.Random;

public class Product {
    private int productId; // 主关键字 (商品编号)
    private String name;
    private String category;
    private double price;
    private int stock;
    private String brand;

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
        int productId = rnd.nextInt(900000) + 100000; // 100000-999999
        String[] categories = {"电子产品", "家居用品", "服装鞋帽", "食品饮料", "图书音像", "运动户外"};
        String[] brands = {"苹果", "华为", "小米", "联想", "格力", "美的", "海尔", "李宁", "安踏", "阿迪达斯"};
        String[] productNames = {"手机", "笔记本电脑", "空调", "洗衣机", "运动鞋", "T恤", "牛奶", "面包", "小说", "篮球"};
        
        String category = categories[rnd.nextInt(categories.length)];
        String brand = brands[rnd.nextInt(brands.length)];
        String name = productNames[rnd.nextInt(productNames.length)];
        double price = 10.0 + rnd.nextDouble() * 990.0; // 10.0-1000.0
        int stock = rnd.nextInt(500) + 10; // 10-509
        
        return new Product(productId, name, category, Math.round(price * 100.0) / 100.0, stock, brand);
    }

    @Override
    public String toString() {
        return String.format("Product{productId=%d, name='%s', category='%s', price=%.2f, stock=%d, brand='%s'}",
                productId, name, category, price, stock, brand);
    }
}