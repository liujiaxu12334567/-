package com.project;

import java.util.Random;

public class Car {
    private int carId; // 主关键字 (车辆ID)
    private String brand;
    private String model;
    private String color;
    private double price; // 价格(万元)
    private int year; // 生产年份

    public Car(int carId, String brand, String model, String color, double price, int year) {
        this.carId = carId;
        this.brand = brand;
        this.model = model;
        this.color = color;
        this.price = price;
        this.year = year;
    }

    public int getCarId() { return carId; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public String getColor() { return color; }
    public double getPrice() { return price; }
    public int getYear() { return year; }

    public void setCarId(int carId) { this.carId = carId; }
    public void setBrand(String brand) { this.brand = brand; }
    public void setModel(String model) { this.model = model; }
    public void setColor(String color) { this.color = color; }
    public void setPrice(double price) { this.price = price; }
    public void setYear(int year) { this.year = year; }

    public static Car random(Random rnd) {
        int id = rnd.nextInt(90000) + 10000; // 10000-99999
        String[] brands = {"奔驰", "宝马", "奥迪", "特斯拉", "比亚迪", "蔚来", "理想", "小鹏"};
        String brand = brands[rnd.nextInt(brands.length)];
        String[] models = {"A6", "X5", "Model 3", "汉", "ES6", "ONE", "P7", "C级", "5系"};
        String model = models[rnd.nextInt(models.length)];
        String[] colors = {"黑色", "白色", "银色", "红色", "蓝色", "灰色"};
        String color = colors[rnd.nextInt(colors.length)];
        double price = 15.0 + rnd.nextDouble() * 85.0; // 15-100万
        int year = 2015 + rnd.nextInt(9); // 2015-2023
        return new Car(id, brand, model, color, Math.round(price * 10.0) / 10.0, year);
    }

    @Override
    public String toString() {
        return String.format("Car{id=%d, brand='%s', model='%s', color='%s', price=%.1f万, year=%d}",
                carId, brand, model, color, price, year);
    }
}
