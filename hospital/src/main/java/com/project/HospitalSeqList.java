package com.project;

public class HospitalSeqList {
    private Hospital[] data;
    private int length;
    private static final int MAX_SIZE = 100;

    public HospitalSeqList() {
        data = new Hospital[MAX_SIZE];
        length = 0;
    }

    public void add(Hospital hospital) {
        if (length < MAX_SIZE) {
            data[length++] = hospital;
        }
    }

    public Hospital get(int index) {
        if (index >= 0 && index < length) {
            return data[index];
        }
        return null;
    }

    public int getLength() {
        return length;
    }

    public Hospital[] getData() {
        return data;
    }

    public void display() {
        System.out.println("\n========== 医院列表 ==========");
        for (int i = 0; i < length; i++) {
            System.out.println((i + 1) + ". " + data[i]);
        }
        System.out.println("==============================\n");
    }
}
