package com.project;

import java.util.Random;

public class Product {
    private int productId;      // 商品ID (主关键字)
    private String name;        // 商品名称
    private String category;    // 类别
    private double price;       // 价格
    private int stock;          // 库存
    private int shelfLife;      // 保质期(天)

    public Product(int productId, String name, String category, double price, int stock, int shelfLife) {
        this.productId = productId;
        this.name = name;
        this.category = category;
        this.price = price;
        this.stock = stock;
        this.shelfLife = shelfLife;
    }

    // 随机生成商品对象
    public static Product random() {
        Random rand = new Random();
        int id = 10000 + rand.nextInt(90000);
        
        String[] names = {"苹果", "香蕉", "牛奶", "面包", "鸡蛋", "大米", "食用油", "矿泉水", "饼干", "方便面"};
        String[] categories = {"水果", "乳制品", "粮油", "饮料", "零食"};
        
        String name = names[rand.nextInt(names.length)];
        String category = categories[rand.nextInt(categories.length)];
        double price = 5.0 + rand.nextDouble() * 95.0;
        int stock = 50 + rand.nextInt(450);
        int shelfLife = 30 + rand.nextInt(335);
        
        return new Product(id, name, category, price, stock, shelfLife);
    }

    public int getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public int getShelfLife() {
        return shelfLife;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + productId +
                ", name='" + name + '\'' +
                ", category='" + category + '\'' +
                ", price=" + String.format("%.2f", price) +
                ", stock=" + stock +
                ", shelfLife=" + shelfLife + "天}";
    }
}
