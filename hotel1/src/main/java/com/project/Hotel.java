package com.project;

import java.util.Random;

public class Hotel {
    private int hotelId; // 主关键字 (酒店ID)
    private String name;
    private String location;
    private int rooms; // 房间数
    private double rating; // 评分 (3.0-5.0)
    private int starLevel; // 星级 (3-5星)

    public Hotel(int hotelId, String name, String location, int rooms, double rating, int starLevel) {
        this.hotelId = hotelId;
        this.name = name;
        this.location = location;
        this.rooms = rooms;
        this.rating = rating;
        this.starLevel = starLevel;
    }

    public int getHotelId() { return hotelId; }
    public String getName() { return name; }
    public String getLocation() { return location; }
    public int getRooms() { return rooms; }
    public double getRating() { return rating; }
    public int getStarLevel() { return starLevel; }

    public void setHotelId(int hotelId) { this.hotelId = hotelId; }
    public void setName(String name) { this.name = name; }
    public void setLocation(String location) { this.location = location; }
    public void setRooms(int rooms) { this.rooms = rooms; }
    public void setRating(double rating) { this.rating = rating; }
    public void setStarLevel(int starLevel) { this.starLevel = starLevel; }

    public static Hotel random(Random rnd) {
        int id = rnd.nextInt(90000) + 10000; // 10000-99999
        String[] brands = {"希尔顿", "万豪", "香格里拉", "洲际", "凯悦", "喜来登", "皇冠假日", "丽思卡尔顿"};
        String[] cities = {"北京", "上海", "广州", "深圳", "杭州", "成都", "武汉", "西安"};
        String brand = brands[rnd.nextInt(brands.length)];
        String city = cities[rnd.nextInt(cities.length)];
        String name = city + brand + "酒店";
        String[] districts = {"CBD", "市中心", "机场", "商业区", "开发区", "高新区", "滨江", "老城区"};
        String location = city + districts[rnd.nextInt(districts.length)];
        int rooms = 100 + rnd.nextInt(401); // 100-500间
        double rating = 3.0 + rnd.nextDouble() * 2.0; // 3.0-5.0
        int starLevel = 3 + rnd.nextInt(3); // 3-5星
        return new Hotel(id, name, location, rooms, Math.round(rating * 10.0) / 10.0, starLevel);
    }

    @Override
    public String toString() {
        return String.format("Hotel{id=%d, name='%s', location='%s', rooms=%d, rating=%.1f, star=%d}",
                hotelId, name, location, rooms, rating, starLevel);
    }
}
