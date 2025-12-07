package com.project;

public class SeqList {
    private Exhibit[] data;
    private int size;
    private static final int DEFAULT_CAPACITY = 100;

    public SeqList() {
        this.data = new Exhibit[DEFAULT_CAPACITY];
        this.size = 0;
    }

    public void add(Exhibit exhibit) {
        if (size >= DEFAULT_CAPACITY) {
            System.out.println("顺序表已满！");
            return;
        }
        data[size++] = exhibit;
    }

    public Exhibit get(int index) {
        if (index < 0 || index >= size) {
            return null;
        }
        return data[index];
    }

    public void set(int index, Exhibit exhibit) {
        if (index < 0 || index >= size) {
            return;
        }
        data[index] = exhibit;
    }

    public int size() {
        return size;
    }

    public Exhibit[] toArray() {
        Exhibit[] arr = new Exhibit[size];
        System.arraycopy(data, 0, arr, 0, size);
        return arr;
    }

    public void fromArray(Exhibit[] arr) {
        size = 0;
        for (Exhibit exhibit : arr) {
            if (size < DEFAULT_CAPACITY) {
                data[size++] = exhibit;
            }
        }
    }

    public void display() {
        for (int i = 0; i < size; i++) {
            System.out.println("[" + i + "] " + data[i]);
        }
    }

    public void clear() {
        size = 0;
    }
}
