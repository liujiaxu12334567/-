package com.project;

import java.util.Random;

public class Flight {
    private int flightId; // 主关键字
    private String flightNumber;
    private String departure;
    private String destination;
    private int passengers;
    private double price;

    public Flight(int flightId, String flightNumber, String departure, String destination, int passengers, double price) {
        this.flightId = flightId;
        this.flightNumber = flightNumber;
        this.departure = departure;
        this.destination = destination;
        this.passengers = passengers;
        this.price = price;
    }

    public int getFlightId() { return flightId; }
    public String getFlightNumber() { return flightNumber; }
    public String getDeparture() { return departure; }
    public String getDestination() { return destination; }
    public int getPassengers() { return passengers; }
    public double getPrice() { return price; }

    public static Flight random(Random rnd) {
        int id = rnd.nextInt(90000) + 10000;
        String[] airlines = {"CA", "MU", "CZ", "HU", "3U", "SC", "ZH", "FM"};
        String airline = airlines[rnd.nextInt(airlines.length)];
        String flightNumber = airline + (1000 + rnd.nextInt(9000));
        String[] cities = {"北京", "上海", "广州", "深圳", "成都", "杭州", "西安", "重庆"};
        String departure = cities[rnd.nextInt(cities.length)];
        String destination = cities[rnd.nextInt(cities.length)];
        while (destination.equals(departure)) {
            destination = cities[rnd.nextInt(cities.length)];
        }
        int passengers = 50 + rnd.nextInt(251);
        double price = 500 + rnd.nextDouble() * 2500;
        return new Flight(id, flightNumber, departure, destination, passengers, Math.round(price * 10.0) / 10.0);
    }

    @Override
    public String toString() {
        return String.format("Flight{id=%d, number='%s', %s→%s, passengers=%d, price=%.1f}",
                flightId, flightNumber, departure, destination, passengers, price);
    }
}
