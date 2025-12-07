package com.project;

public class FitnessPlanSeqList {
    private FitnessPlan[] data;
    private int size;
    private static final int DEFAULT_CAPACITY = 16;

    public FitnessPlanSeqList() {
        this(DEFAULT_CAPACITY);
    }

    public FitnessPlanSeqList(int capacity) {
        data = new FitnessPlan[capacity];
        size = 0;
    }

    // 添加元素
    public void add(FitnessPlan plan) {
        ensureCapacity();
        data[size++] = plan;
    }

    // 获取元素
    public FitnessPlan get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        return data[index];
    }

    // 设置元素
    public void set(int index, FitnessPlan plan) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        data[index] = plan;
    }

    // 删除元素
    public FitnessPlan remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        FitnessPlan removed = data[index];
        for (int i = index; i < size - 1; i++) {
            data[i] = data[i + 1];
        }
        data[--size] = null;
        return removed;
    }

    // 获取大小
    public int size() {
        return size;
    }

    // 是否为空
    public boolean isEmpty() {
        return size == 0;
    }

    // 清空列表
    public void clear() {
        for (int i = 0; i < size; i++) {
            data[i] = null;
        }
        size = 0;
    }

    // 转换为数组
    public FitnessPlan[] toArray() {
        FitnessPlan[] result = new FitnessPlan[size];
        System.arraycopy(data, 0, result, 0, size);
        return result;
    }

    // 确保容量
    private void ensureCapacity() {
        if (size == data.length) {
            FitnessPlan[] newData = new FitnessPlan[data.length * 2];
            System.arraycopy(data, 0, newData, 0, size);
            data = newData;
        }
    }
}