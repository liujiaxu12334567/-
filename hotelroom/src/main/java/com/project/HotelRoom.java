package com.project;

import java.util.Random;

public class HotelRoom {
    private int roomNumber; // 房间号，主关键字
    private String roomType; // 房间类型
    private double price; // 价格（元/晚）
    private int capacity; // 容纳人数
    private String status; // 状态（空闲/已预订/已入住）
    private boolean hasView; // 是否有景观

    public HotelRoom() {}

    public HotelRoom(int roomNumber, String roomType, double price, int capacity, String status, boolean hasView) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.price = price;
        this.capacity = capacity;
        this.status = status;
        this.hasView = hasView;
    }

    public int getRoomNumber() { return roomNumber; }
    public void setRoomNumber(int roomNumber) { this.roomNumber = roomNumber; }

    public String getRoomType() { return roomType; }
    public void setRoomType(String roomType) { this.roomType = roomType; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public boolean isHasView() { return hasView; }
    public void setHasView(boolean hasView) { this.hasView = hasView; }

    // 随机生成酒店房间数据
    public static HotelRoom random(Random rnd) {
        // 生成100-999的房间号
        int roomNumber = rnd.nextInt(900) + 100;
        
        String[] roomTypes = {"标准间", "大床房", "套房", "家庭房", "豪华间"};
        String roomType = roomTypes[rnd.nextInt(roomTypes.length)];
        
        // 根据房间类型设置价格和容量
        double price = 0;
        int capacity = 0;
        switch (roomType) {
            case "标准间":
                price = 200 + rnd.nextDouble() * 100;
                capacity = 2;
                break;
            case "大床房":
                price = 250 + rnd.nextDouble() * 100;
                capacity = 2;
                break;
            case "套房":
                price = 500 + rnd.nextDouble() * 200;
                capacity = 4;
                break;
            case "家庭房":
                price = 350 + rnd.nextDouble() * 150;
                capacity = 3;
                break;
            case "豪华间":
                price = 400 + rnd.nextDouble() * 150;
                capacity = 2;
                break;
        }
        
        String[] statuses = {"空闲", "已预订", "已入住"};
        String status = statuses[rnd.nextInt(statuses.length)];
        
        boolean hasView = rnd.nextBoolean();
        
        return new HotelRoom(roomNumber, roomType, Math.round(price * 10) / 10.0, capacity, status, hasView);
    }

    @Override
    public String toString() {
        return String.format("HotelRoom{roomNumber=%d, roomType='%s', price=%.1f, capacity=%d, status='%s', hasView=%b}",
                roomNumber, roomType, price, capacity, status, hasView);
    }
}