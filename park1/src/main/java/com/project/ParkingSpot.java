package com.project;

import java.util.Random;

public class ParkingSpot {
    private int spotId; // 主关键字
    private String floor;
    private String section;
    private String carNumber;
    private double fee;
    private int hours;

    public ParkingSpot(int spotId, String floor, String section, String carNumber, double fee, int hours) {
        this.spotId = spotId;
        this.floor = floor;
        this.section = section;
        this.carNumber = carNumber;
        this.fee = fee;
        this.hours = hours;
    }

    public int getSpotId() { return spotId; }
    public String getFloor() { return floor; }
    public String getSection() { return section; }
    public String getCarNumber() { return carNumber; }
    public double getFee() { return fee; }
    public int getHours() { return hours; }

    public static ParkingSpot random(Random rnd) {
        int id = rnd.nextInt(9000) + 1000;
        String floor = "F" + (rnd.nextInt(5) + 1);
        String[] sections = {"A", "B", "C", "D", "E", "F"};
        String section = sections[rnd.nextInt(sections.length)] + (rnd.nextInt(50) + 1);
        String[] provinces = {"京", "沪", "粤", "浙", "苏", "鲁", "川", "湘"};
        String carNumber = provinces[rnd.nextInt(provinces.length)] + 
                          (char)('A' + rnd.nextInt(10)) + 
                          String.format("%05d", rnd.nextInt(100000));
        double feePerHour = 5 + rnd.nextDouble() * 10;
        int hours = rnd.nextInt(12) + 1;
        double fee = feePerHour * hours;
        return new ParkingSpot(id, floor, section, carNumber, Math.round(fee * 100.0) / 100.0, hours);
    }

    @Override
    public String toString() {
        return String.format("ParkingSpot{id=%d, floor='%s', section='%s', car='%s', fee=%.2f, hours=%d}",
                spotId, floor, section, carNumber, fee, hours);
    }
}
