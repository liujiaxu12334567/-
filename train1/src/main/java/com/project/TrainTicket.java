package com.project;

import java.util.Random;

public class TrainTicket {
    private int ticketId; // 主关键字
    private String trainNumber;
    private String departure;
    private String destination;
    private double price;
    private int seatNumber;

    public TrainTicket(int ticketId, String trainNumber, String departure, String destination, double price, int seatNumber) {
        this.ticketId = ticketId;
        this.trainNumber = trainNumber;
        this.departure = departure;
        this.destination = destination;
        this.price = price;
        this.seatNumber = seatNumber;
    }

    public int getTicketId() { return ticketId; }
    public String getTrainNumber() { return trainNumber; }
    public String getDeparture() { return departure; }
    public String getDestination() { return destination; }
    public double getPrice() { return price; }
    public int getSeatNumber() { return seatNumber; }

    public static TrainTicket random(Random rnd) {
        int id = rnd.nextInt(90000) + 10000;
        String[] prefixes = {"G", "D", "K", "T", "Z"};
        String trainNumber = prefixes[rnd.nextInt(prefixes.length)] + (100 + rnd.nextInt(900));
        String[] cities = {"北京", "上海", "广州", "深圳", "杭州", "南京", "武汉", "成都", "西安", "重庆"};
        String departure = cities[rnd.nextInt(cities.length)];
        String destination = cities[rnd.nextInt(cities.length)];
        while (destination.equals(departure)) {
            destination = cities[rnd.nextInt(cities.length)];
        }
        double price = 50 + rnd.nextDouble() * 450;
        int seatNumber = rnd.nextInt(100) + 1;
        return new TrainTicket(id, trainNumber, departure, destination, Math.round(price * 10.0) / 10.0, seatNumber);
    }

    @Override
    public String toString() {
        return String.format("Ticket{id=%d, train='%s', %s→%s, seat=%d, price=%.1f}",
                ticketId, trainNumber, departure, destination, seatNumber, price);
    }
}
