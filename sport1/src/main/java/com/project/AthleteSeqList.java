package com.project;

public class AthleteSeqList {
    private Athlete[] data;
    private int length;
    private static final int MAX_SIZE = 100;

    public AthleteSeqList() {
        data = new Athlete[MAX_SIZE];
        length = 0;
    }

    public void add(Athlete athlete) {
        if (length < MAX_SIZE) {
            data[length++] = athlete;
        }
    }

    public Athlete get(int index) {
        return (index >= 0 && index < length) ? data[index] : null;
    }

    public int getLength() { return length; }
    public Athlete[] getData() { return data; }

    public void display() {
        System.out.println("\n========== 运动员列表 ==========");
        for (int i = 0; i < length; i++) {
            System.out.println((i + 1) + ". " + data[i]);
        }
        System.out.println("==============================\n");
    }
}
