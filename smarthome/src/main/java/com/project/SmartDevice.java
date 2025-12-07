package com.project;

import java.util.Random;

public class SmartDevice {
    private int deviceId; // 主关键字
    private String deviceName;
    private String deviceType;
    private String brand;
    private double powerConsumption;
    private boolean isOnline;

    public SmartDevice() {}

    public SmartDevice(int deviceId, String deviceName, String deviceType, String brand, double powerConsumption, boolean isOnline) {
        this.deviceId = deviceId;
        this.deviceName = deviceName;
        this.deviceType = deviceType;
        this.brand = brand;
        this.powerConsumption = powerConsumption;
        this.isOnline = isOnline;
    }

    // 随机生成智能设备数据
    public static SmartDevice random(Random rnd) {
        String[] deviceNames = {"智能灯泡", "智能插座", "智能门锁", "智能摄像头", "智能空调", 
                              "智能窗帘", "智能音箱", "智能冰箱", "智能洗衣机", "智能扫地机器人"};
        String[] deviceTypes = {"照明", "插座", "安防", "娱乐", "家电", "清洁"};
        String[] brands = {"小米", "华为", "苹果", "三星", "海尔", "美的", "格力", "索尼"};

        return new SmartDevice(
            rnd.nextInt(90000) + 10000, // 10000-99999
            deviceNames[rnd.nextInt(deviceNames.length)],
            deviceTypes[rnd.nextInt(deviceTypes.length)],
            brands[rnd.nextInt(brands.length)],
            10 + rnd.nextDouble() * 90, // 10-100W
            rnd.nextBoolean()
        );
    }

    // Getter和Setter方法
    public int getDeviceId() { return deviceId; }
    public void setDeviceId(int deviceId) { this.deviceId = deviceId; }

    public String getDeviceName() { return deviceName; }
    public void setDeviceName(String deviceName) { this.deviceName = deviceName; }

    public String getDeviceType() { return deviceType; }
    public void setDeviceType(String deviceType) { this.deviceType = deviceType; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public double getPowerConsumption() { return powerConsumption; }
    public void setPowerConsumption(double powerConsumption) { this.powerConsumption = powerConsumption; }

    public boolean isOnline() { return isOnline; }
    public void setOnline(boolean online) { isOnline = online; }

    @Override
    public String toString() {
        return String.format("设备ID:%-6d 名称:%-8s 类型:%-4s 品牌:%-4s 功耗:%.1fW 状态:%s", 
                           deviceId, deviceName, deviceType, brand, powerConsumption, 
                           isOnline ? "在线" : "离线");
    }
}