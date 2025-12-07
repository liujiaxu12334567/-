package com.project;

import java.util.Random;

/**
 * 仓库实体类
 * 包含6个属性：仓库ID、名称、地址、面积、容量、建造年份
 */
public class Warehouse {
    private int warehouseId;     // 主关键字：仓库ID
    private String name;         // 仓库名称
    private String address;      // 地址
    private int area;            // 面积(平方米)
    private int capacity;        // 容量(吨)
    private int buildYear;       // 建造年份

    public Warehouse(int warehouseId, String name, String address, int area, int capacity, int buildYear) {
        this.warehouseId = warehouseId;
        this.name = name;
        this.address = address;
        this.area = area;
        this.capacity = capacity;
        this.buildYear = buildYear;
    }

    /**
     * 随机生成仓库对象
     */
    public static Warehouse random() {
        Random rand = new Random();
        int id = 10000 + rand.nextInt(90000);
        
        String[] names = {"中央仓库", "东区仓库", "西区仓库", "南区仓库", "北区仓库",
                         "物流中心", "配送中心", "储运仓库", "冷链仓库", "智能仓库"};
        String[] addresses = {"北京市", "上海市", "广州市", "深圳市", "成都市",
                             "杭州市", "武汉市", "西安市", "南京市", "重庆市"};
        
        String name = names[rand.nextInt(names.length)];
        String address = addresses[rand.nextInt(addresses.length)];
        int area = 5000 + rand.nextInt(45001);      // 5000-50000平方米
        int capacity = 1000 + rand.nextInt(9001);   // 1000-10000吨
        int buildYear = 2010 + rand.nextInt(15);    // 2010-2024年
        
        return new Warehouse(id, name, address, area, capacity, buildYear);
    }

    public int getWarehouseId() { return warehouseId; }
    public String getName() { return name; }
    public String getAddress() { return address; }
    public int getArea() { return area; }
    public int getCapacity() { return capacity; }
    public int getBuildYear() { return buildYear; }

    @Override
    public String toString() {
        return String.format("Warehouse[ID=%d, 名称=%s, 地址=%s, 面积=%d㎡, 容量=%d吨, 建造年份=%d]",
                warehouseId, name, address, area, capacity, buildYear);
    }
}
