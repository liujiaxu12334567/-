package com.project;

import java.util.Random;

public class TouristSpot {
    private int spotId;          // 景点ID（主关键字）
    private String spotName;      // 景点名称
    private String location;      // 地理位置
    private String category;      // 景点类别
    private int rating;          // 评分（1-5）
    private String description;   // 景点描述

    public TouristSpot() {}

    public TouristSpot(int spotId, String spotName, String location, String category, int rating, String description) {
        this.spotId = spotId;
        this.spotName = spotName;
        this.location = location;
        this.category = category;
        this.rating = rating;
        this.description = description;
    }

    // 随机生成旅游景点数据
    public static TouristSpot random(Random rnd) {
        String[] spotNames = {"长城", "故宫", "西湖", "黄山", "九寨沟", "张家界", "桂林山水", "兵马俑", "布达拉宫", "颐和园"};
        String[] locations = {"北京", "杭州", "安徽", "四川", "湖南", "广西", "陕西", "西藏", "上海", "江苏"};
        String[] categories = {"自然景观", "历史遗迹", "文化古迹", "现代建筑", "主题公园", "博物馆", "宗教圣地", "海滨度假"};
        String[] descriptions = {"世界文化遗产", "国家5A级景区", "著名旅游胜地", "热门打卡地", "历史悠久的古迹"};
        
        return new TouristSpot(
            rnd.nextInt(9000) + 1000,  // 1000-9999
            spotNames[rnd.nextInt(spotNames.length)],
            locations[rnd.nextInt(locations.length)],
            categories[rnd.nextInt(categories.length)],
            rnd.nextInt(5) + 1,        // 1-5分
            descriptions[rnd.nextInt(descriptions.length)]
        );
    }

    // Getter和Setter方法
    public int getSpotId() { return spotId; }
    public void setSpotId(int spotId) { this.spotId = spotId; }
    
    public String getSpotName() { return spotName; }
    public void setSpotName(String spotName) { this.spotName = spotName; }
    
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    
    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    @Override
    public String toString() {
        return String.format("TouristSpot{spotId=%d, spotName='%s', location='%s', category='%s', rating=%d, description='%s'}",
                spotId, spotName, location, category, rating, description);
    }
}