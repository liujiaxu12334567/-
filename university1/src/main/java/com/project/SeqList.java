package com.project;

public class SeqList {
    private Course[] data;
    private int size;
    private static final int DEFAULT_CAPACITY = 100;

    public SeqList() {
        this.data = new Course[DEFAULT_CAPACITY];
        this.size = 0;
    }

    public void add(Course course) {
        if (size >= DEFAULT_CAPACITY) {
            System.out.println("顺序表已满！");
            return;
        }
        data[size++] = course;
    }

    public Course get(int index) {
        if (index < 0 || index >= size) {
            return null;
        }
        return data[index];
    }

    public void set(int index, Course course) {
        if (index < 0 || index >= size) {
            return;
        }
        data[index] = course;
    }

    public int size() {
        return size;
    }

    public Course[] toArray() {
        Course[] arr = new Course[size];
        System.arraycopy(data, 0, arr, 0, size);
        return arr;
    }

    public void fromArray(Course[] arr) {
        size = 0;
        for (Course course : arr) {
            if (size < DEFAULT_CAPACITY) {
                data[size++] = course;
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
