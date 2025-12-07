package com.project;

import java.util.Random;

public class Hospital {
    private int hospitalId; // 主关键字 (医院ID)
    private String name;
    private String location;
    private int beds; // 床位数
    private double rating; // 评分 (1.0-5.0)
    private int foundYear; // 成立年份

    public Hospital(int hospitalId, String name, String location, int beds, double rating, int foundYear) {
        this.hospitalId = hospitalId;
        this.name = name;
        this.location = location;
        this.beds = beds;
        this.rating = rating;
        this.foundYear = foundYear;
    }

    public int getHospitalId() { return hospitalId; }
    public String getName() { return name; }
    public String getLocation() { return location; }
    public int getBeds() { return beds; }
    public double getRating() { return rating; }
    public int getFoundYear() { return foundYear; }

    public void setHospitalId(int hospitalId) { this.hospitalId = hospitalId; }
    public void setName(String name) { this.name = name; }
    public void setLocation(String location) { this.location = location; }
    public void setBeds(int beds) { this.beds = beds; }
    public void setRating(double rating) { this.rating = rating; }
    public void setFoundYear(int foundYear) { this.foundYear = foundYear; }

    public static Hospital random(Random rnd) {
        int id = rnd.nextInt(9000) + 1000; // 1000-9999
        String[] prefixes = {"市立", "省立", "协和", "人民", "中医", "儿童", "妇幼", "康复"};
        String[] cities = {"北京", "上海", "广州", "深圳", "杭州", "成都", "武汉", "西安"};
        String prefix = prefixes[rnd.nextInt(prefixes.length)];
        String city = cities[rnd.nextInt(cities.length)];
        String name = city + prefix + "医院";
        String[] districts = {"海淀区", "朝阳区", "西城区", "东城区", "浦东区", "黄浦区", "天河区", "越秀区"};
        String location = city + districts[rnd.nextInt(districts.length)];
        int beds = 200 + rnd.nextInt(801); // 200-1000床
        double rating = 3.0 + rnd.nextDouble() * 2.0; // 3.0-5.0
        int foundYear = 1950 + rnd.nextInt(74); // 1950-2023
        return new Hospital(id, name, location, beds, Math.round(rating * 10.0) / 10.0, foundYear);
    }

    @Override
    public String toString() {
        return String.format("Hospital{id=%d, name='%s', location='%s', beds=%d, rating=%.1f, foundYear=%d}",
                hospitalId, name, location, beds, rating, foundYear);
    }
}
