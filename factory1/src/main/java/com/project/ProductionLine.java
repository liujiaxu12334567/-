package com.project;

import java.util.Random;

public class ProductionLine {
    private int lineId;          // 生产线ID (主关键字)
    private String lineName;     // 生产线名称
    private String productType;  // 产品类型
    private int capacity;        // 产能(件/天)
    private double efficiency;   // 效率(%)
    private int installYear;     // 安装年份

    public ProductionLine(int lineId, String lineName, String productType, 
                         int capacity, double efficiency, int installYear) {
        this.lineId = lineId;
        this.lineName = lineName;
        this.productType = productType;
        this.capacity = capacity;
        this.efficiency = efficiency;
        this.installYear = installYear;
    }

    // 随机生成生产线对象
    public static ProductionLine random() {
        Random rand = new Random();
        int id = 10000 + rand.nextInt(90000);
        
        String[] names = {"A线", "B线", "C线", "D线", "E线", "F线", "G线", "H线", "I线", "J线"};
        String[] types = {"电子产品", "机械零件", "食品加工", "纺织品", "化工产品"};
        
        String lineName = names[rand.nextInt(names.length)];
        String productType = types[rand.nextInt(types.length)];
        int capacity = 100 + rand.nextInt(900);
        double efficiency = 60.0 + rand.nextDouble() * 40.0;
        int installYear = 2000 + rand.nextInt(25);
        
        return new ProductionLine(id, lineName, productType, capacity, efficiency, installYear);
    }

    public int getLineId() {
        return lineId;
    }

    public String getLineName() {
        return lineName;
    }

    public String getProductType() {
        return productType;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getEfficiency() {
        return efficiency;
    }

    public int getInstallYear() {
        return installYear;
    }

    @Override
    public String toString() {
        return "ProductionLine{" +
                "id=" + lineId +
                ", name='" + lineName + '\'' +
                ", type='" + productType + '\'' +
                ", capacity=" + capacity + "件/天" +
                ", efficiency=" + String.format("%.1f", efficiency) + "%" +
                ", year=" + installYear + "}";
    }
}
