package com.project;

import java.util.Arrays;

/**
 * 顺序表数据结构
 */
public class SeqList {
    private Cinema[] data;
    private int size;
    private static final int INITIAL_CAPACITY = 20;

    public SeqList() {
        this.data = new Cinema[INITIAL_CAPACITY];
        this.size = 0;
    }

    /**
     * 添加元素
     */
    public void add(Cinema cinema) {
        if (size >= data.length) {
            resize();
        }
        data[size++] = cinema;
    }

    /**
     * 扩容
     */
    private void resize() {
        data = Arrays.copyOf(data, data.length * 2);
    }

    /**
     * 获取元素
     */
    public Cinema get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("索引越界: " + index);
        }
        return data[index];
    }

    /**
     * 设置元素
     */
    public void set(int index, Cinema cinema) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("索引越界: " + index);
        }
        data[index] = cinema;
    }

    /**
     * 获取大小
     */
    public int size() {
        return size;
    }

    /**
     * 转换为数组
     */
    public Cinema[] toArray() {
        return Arrays.copyOf(data, size);
    }

    /**
     * 显示所有数据
     */
    public void display() {
        System.out.println("\n========== 当前所有电影院数据 ==========");
        for (int i = 0; i < size; i++) {
            System.out.println((i + 1) + ". " + data[i]);
        }
        System.out.println("总计: " + size + " 条记录\n");
    }
}
