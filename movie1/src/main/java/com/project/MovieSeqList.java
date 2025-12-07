package com.project;

import java.util.Arrays;

public class MovieSeqList {
    private Movie[] data;
    private int size;

    public MovieSeqList(int capacity) {
        this.data = new Movie[Math.max(1, capacity)];
        this.size = 0;
    }

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    public void add(Movie m) {
        ensureCapacity(size + 1);
        data[size++] = m;
    }

    public Movie get(int index) {
        rangeCheck(index);
        return data[index];
    }

    public void set(int index, Movie m) {
        rangeCheck(index);
        data[index] = m;
    }

    public Movie[] toArray() {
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
