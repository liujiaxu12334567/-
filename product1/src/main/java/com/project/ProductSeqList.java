package com.project;

import java.util.Arrays;

public class ProductSeqList {
    private Product[] data;
    private int size;

    public ProductSeqList(int capacity) {
        this.data = new Product[Math.max(1, capacity)];
        this.size = 0;
    }

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    public void add(Product p) {
        ensureCapacity(size + 1);
        data[size++] = p;
    }

    public Product get(int index) {
        rangeCheck(index);
        return data[index];
    }

    public void set(int index, Product p) {
        rangeCheck(index);
        data[index] = p;
    }

    public Product[] toArray() {
        return Arrays.copyOf(data, size);
    }

    public void clear() {
        Arrays.fill(data, 0, size, null);
        size = 0;
    }

    private void ensureCapacity(int minCap) {
        if (minCap > data.length) {
            int newCap = Math.max(minCap, data.length * 2);
            data = Arrays.copyOf(data, newCap);
        }
    }

    private void rangeCheck(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
    }
}
