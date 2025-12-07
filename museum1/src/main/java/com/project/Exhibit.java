package com.project;

import java.util.Random;

public class Exhibit {
    private int exhibitId;      // 展品ID (主关键字)
    private String name;        // 展品名称
    private String category;    // 类别
    private String era;         // 年代
    private double value;       // 价值(万元)
    private int acquisitionYear; // 收藏年份

    public Exhibit(int exhibitId, String name, String category, String era, double value, int acquisitionYear) {
        this.exhibitId = exhibitId;
        this.name = name;
        this.category = category;
        this.era = era;
        this.value = value;
        this.acquisitionYear = acquisitionYear;
    }

    // 随机生成展品对象
    public static Exhibit random() {
        Random rand = new Random();
        int id = 10000 + rand.nextInt(90000);
        
        String[] names = {"青花瓷瓶", "唐三彩马", "青铜鼎", "玉璧", "书法卷轴", 
                         "山水画", "陶俑", "金饰", "石雕", "漆器"};
        String[] categories = {"瓷器", "青铜器", "玉器", "书画", "雕塑"};
        String[] eras = {"商周", "秦汉", "唐宋", "明清", "近代"};
        
        String name = names[rand.nextInt(names.length)];
        String category = categories[rand.nextInt(categories.length)];
        String era = eras[rand.nextInt(eras.length)];
        double value = 100.0 + rand.nextDouble() * 9900.0;
        int acquisitionYear = 1990 + rand.nextInt(35);
        
        return new Exhibit(id, name, category, era, value, acquisitionYear);
    }

    public int getExhibitId() {
        return exhibitId;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public String getEra() {
        return era;
    }

    public double getValue() {
        return value;
    }

    public int getAcquisitionYear() {
        return acquisitionYear;
    }

    @Override
    public String toString() {
        return "Exhibit{" +
                "id=" + exhibitId +
                ", name='" + name + '\'' +
                ", category='" + category + '\'' +
                ", era='" + era + '\'' +
                ", value=" + String.format("%.2f", value) + "万" +
                ", year=" + acquisitionYear + "}";
    }
}
