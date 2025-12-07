package com.project;

import java.util.Random;

public class Laptop {
    private int laptopId; // 主关键字
    private String brand;
    private String model;
    private String cpu;
    private double price;
    private int releaseYear;

    public Laptop(int laptopId, String brand, String model, String cpu, double price, int releaseYear) {
        this.laptopId = laptopId;
        this.brand = brand;
        this.model = model;
        this.cpu = cpu;
        this.price = price;
        this.releaseYear = releaseYear;
    }

    public int getLaptopId() { return laptopId; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public String getCpu() { return cpu; }
    public double getPrice() { return price; }
    public int getReleaseYear() { return releaseYear; }

    public static Laptop random(Random rnd) {
        int id = rnd.nextInt(9000) + 1000;
        String[] brands = {"联想", "戴尔", "惠普", "华硕", "宏碁", "苹果", "微软", "华为"};
        String brand = brands[rnd.nextInt(brands.length)];
        String model = brand + " " + (char)('A' + rnd.nextInt(10)) + (100 + rnd.nextInt(900));
        String[] cpus = {"Intel i5", "Intel i7", "Intel i9", "AMD R5", "AMD R7", "AMD R9", "M1", "M2"};
        String cpu = cpus[rnd.nextInt(cpus.length)];
        double price = 3000 + rnd.nextDouble() * 12000;
        int releaseYear = 2018 + rnd.nextInt(6);
        return new Laptop(id, brand, model, cpu, Math.round(price * 100.0) / 100.0, releaseYear);
    }

    @Override
    public String toString() {
        return String.format("Laptop{id=%d, brand='%s', model='%s', cpu='%s', price=%.2f, year=%d}",
                laptopId, brand, model, cpu, price, releaseYear);
    }
}
