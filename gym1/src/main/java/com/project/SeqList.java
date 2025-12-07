package com.project;

import java.util.Arrays;

public class SeqList {
    private GymMember[] data;
    private int size;
    private static final int INITIAL_CAPACITY = 20;

    public SeqList() {
        this.data = new GymMember[INITIAL_CAPACITY];
        this.size = 0;
    }

    public void add(GymMember member) {
        if (size >= data.length) {
            resize();
        }
        data[size++] = member;
    }

    private void resize() {
        data = Arrays.copyOf(data, data.length * 2);
    }

    public GymMember get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("索引越界: " + index);
        }
        return data[index];
    }

    public void set(int index, GymMember member) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("索引越界: " + index);
        }
        data[index] = member;
    }

    public int size() {
        return size;
    }

    public GymMember[] toArray() {
        return Arrays.copyOf(data, size);
    }

    public void display() {
        System.out.println("\n========== 当前所有健身房会员数据 ==========");
        for (int i = 0; i < size; i++) {
            System.out.println((i + 1) + ". " + data[i]);
        }
        System.out.println("总计: " + size + " 条记录\n");
    }
}
