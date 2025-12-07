package com.project;

import java.util.Random;

public class Restaurant {
    private int restaurantId; // 主关键字 (餐厅ID)
    private String name;
    private String cuisine; // 菜系
    private String location;
    private double rating; // 评分 (3.0-5.0)
    private int capacity; // 容量(座位数)

    public Restaurant(int restaurantId, String name, String cuisine, String location, double rating, int capacity) {
        this.restaurantId = restaurantId;
        this.name = name;
        this.cuisine = cuisine;
        this.location = location;
        this.rating = rating;
        this.capacity = capacity;
    }

    public int getRestaurantId() { return restaurantId; }
    public String getName() { return name; }
    public String getCuisine() { return cuisine; }
    public String getLocation() { return location; }
    public double getRating() { return rating; }
    public int getCapacity() { return capacity; }

    public void setRestaurantId(int restaurantId) { this.restaurantId = restaurantId; }
    public void setName(String name) { this.name = name; }
    public void setCuisine(String cuisine) { this.cuisine = cuisine; }
    public void setLocation(String location) { this.location = location; }
    public void setRating(double rating) { this.rating = rating; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    public static Restaurant random(Random rnd) {
        int id = rnd.nextInt(90000) + 10000; // 10000-99999
        String[] prefixes = {"老", "新", "金", "银", "御", "品", "味", "香"};
        String[] names = {"川香", "湘味", "粤港", "江南", "北京", "东北", "西北", "家常"};
        String[] suffixes = {"阁", "轩", "楼", "府", "居", "坊", "餐厅", "酒家"};
        String name = prefixes[rnd.nextInt(prefixes.length)] + 
                     names[rnd.nextInt(names.length)] + 
                     suffixes[rnd.nextInt(suffixes.length)];
        String[] cuisines = {"川菜", "湘菜", "粤菜", "鲁菜", "苏菜", "浙菜", "闽菜", "徽菜"};
        String cuisine = cuisines[rnd.nextInt(cuisines.length)];
        String[] cities = {"北京", "上海", "广州", "深圳", "杭州", "成都", "武汉", "西安"};
        String[] districts = {"朝阳区", "海淀区", "浦东区", "天河区", "西城区", "东城区", "黄浦区", "越秀区"};
        String location = cities[rnd.nextInt(cities.length)] + districts[rnd.nextInt(districts.length)];
        double rating = 3.0 + rnd.nextDouble() * 2.0; // 3.0-5.0
        int capacity = 50 + rnd.nextInt(201); // 50-250座
        return new Restaurant(id, name, cuisine, location, Math.round(rating * 10.0) / 10.0, capacity);
    }

    @Override
    public String toString() {
        return String.format("Restaurant{id=%d, name='%s', cuisine='%s', location='%s', rating=%.1f, capacity=%d}",
                restaurantId, name, cuisine, location, rating, capacity);
    }
}
