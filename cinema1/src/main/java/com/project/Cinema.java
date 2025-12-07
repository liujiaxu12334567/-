package com.project;

import java.util.Random;

/**
 * 电影院实体类
 * 包含6个属性：影院ID、名称、位置、影厅数、座位数、开业年份
 */
public class Cinema {
    private int cinemaId;        // 主关键字：影院ID
    private String name;         // 影院名称
    private String location;     // 位置
    private int halls;           // 影厅数量
    private int seats;           // 总座位数
    private int openYear;        // 开业年份

    public Cinema(int cinemaId, String name, String location, int halls, int seats, int openYear) {
        this.cinemaId = cinemaId;
        this.name = name;
        this.location = location;
        this.halls = halls;
        this.seats = seats;
        this.openYear = openYear;
    }

    /**
     * 随机生成电影院对象
     */
    public static Cinema random() {
        Random rand = new Random();
        int id = 10000 + rand.nextInt(90000);  // 10000-99999
        
        String[] names = {"万达影城", "CGV影城", "博纳国际影城", "金逸影城", "大地影院", 
                         "横店电影城", "星美国际影城", "保利国际影城", "百老汇电影中心", "UME国际影城"};
        String[] locations = {"朝阳区", "海淀区", "东城区", "西城区", "丰台区", 
                             "石景山区", "通州区", "昌平区", "大兴区", "顺义区"};
        
        String name = names[rand.nextInt(names.length)];
        String location = locations[rand.nextInt(locations.length)];
        int halls = 5 + rand.nextInt(11);      // 5-15个影厅
        int seats = 500 + rand.nextInt(1501);  // 500-2000个座位
        int openYear = 2010 + rand.nextInt(15); // 2010-2024年
        
        return new Cinema(id, name, location, halls, seats, openYear);
    }

    // Getters
    public int getCinemaId() { return cinemaId; }
    public String getName() { return name; }
    public String getLocation() { return location; }
    public int getHalls() { return halls; }
    public int getSeats() { return seats; }
    public int getOpenYear() { return openYear; }

    @Override
    public String toString() {
        return String.format("Cinema[ID=%d, 名称=%s, 位置=%s, 影厅=%d个, 座位=%d个, 开业年份=%d]",
                cinemaId, name, location, halls, seats, openYear);
    }
}
