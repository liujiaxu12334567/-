package com.project;

public class OnlineCourseSeqList {
    private OnlineCourse[] data;
    private int size;
    private int capacity;

    public OnlineCourseSeqList() {
        this(16);
    }

    public OnlineCourseSeqList(int initialCapacity) {
        this.capacity = initialCapacity;
        this.data = new OnlineCourse[capacity];
        this.size = 0;
    }

    // 添加元素
    public void add(OnlineCourse course) {
        if (size >= capacity) {
            resize();
        }
        data[size++] = course;
    }

    // 获取元素
    public OnlineCourse get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        return data[index];
    }

    // 设置元素
    public void set(int index, OnlineCourse course) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        data[index] = course;
    }

    // 删除元素
    public OnlineCourse remove(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        OnlineCourse removed = data[index];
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
    public OnlineCourse[] toArray() {
        OnlineCourse[] result = new OnlineCourse[size];
        System.arraycopy(data, 0, result, 0, size);
        return result;
    }

    // 数组扩容
    private void resize() {
        capacity *= 2;
        OnlineCourse[] newData = new OnlineCourse[capacity];
        System.arraycopy(data, 0, newData, 0, size);
        data = newData;
    }
}