package com.project;

public class FlightSeqList {
    private Flight[] data;
    private int length;
    private static final int MAX_SIZE = 100;

    public FlightSeqList() {
        data = new Flight[MAX_SIZE];
        length = 0;
    }

    public void add(Flight flight) {
        if (length < MAX_SIZE) {
            data[length++] = flight;
        }
    }

    public Flight get(int index) {
        return (index >= 0 && index < length) ? data[index] : null;
    }

    public int getLength() { return length; }
    public Flight[] getData() { return data; }

    public void display() {
        System.out.println("\n========== 航班列表 ==========");
        for (int i = 0; i < length; i++) {
            System.out.println((i + 1) + ". " + data[i]);
        }
        System.out.println("==============================\n");
    }
}
