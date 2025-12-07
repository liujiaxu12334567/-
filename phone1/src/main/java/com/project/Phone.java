package com.project;

import java.util.Random;

public class Phone {
    private int phoneId; // 主关键字
    private String brand;
    private String model;
    private String color;
    private double price;
    private int releaseYear;

    public Phone(int phoneId, String brand, String model, String color, double price, int releaseYear) {
        this.phoneId = phoneId;
        this.brand = brand;
        this.model = model;
        this.color = color;
        this.price = price;
        this.releaseYear = releaseYear;
    }

    public int getPhoneId() { return phoneId; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public String getColor() { return color; }
    public double getPrice() { return price; }
    public int getReleaseYear() { return releaseYear; }

    public static Phone random(Random rnd) {
        int id = rnd.nextInt(9000) + 1000;
        String[] brands = {"苹果", "华为", "小米", "OPPO", "vivo", "三星", "荣耀", "魅族"};
        String brand = brands[rnd.nextInt(brands.length)];
        String model = brand + " " + (rnd.nextInt(20) + 10);
        String[] colors = {"黑色", "白色", "蓝色", "金色", "银色", "紫色", "绿色", "红色"};
        String color = colors[rnd.nextInt(colors.length)];
        double price = 1000 + rnd.nextDouble() * 8000;
        int releaseYear = 2018 + rnd.nextInt(6);
        return new Phone(id, brand, model, color, Math.round(price * 100.0) / 100.0, releaseYear);
    }

    @Override
    public String toString() {
        return String.format("Phone{id=%d, brand='%s', model='%s', color='%s', price=%.2f, year=%d}",
                phoneId, brand, model, color, price, releaseYear);
    }
}
