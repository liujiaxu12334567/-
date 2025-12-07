package com.project;

import java.util.Arrays;

public class SongSeqList {
    private Song[] data;
    private int size;

    public SongSeqList(int capacity) {
        this.data = new Song[Math.max(1, capacity)];
        this.size = 0;
    }

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    public void add(Song s) {
        ensureCapacity(size + 1);
        data[size++] = s;
    }

    public Song get(int index) {
        rangeCheck(index);
        return data[index];
    }

    public void set(int index, Song s) {
        rangeCheck(index);
        data[index] = s;
    }

    public Song[] toArray() {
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
