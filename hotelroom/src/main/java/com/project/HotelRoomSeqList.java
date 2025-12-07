package com.project;

import java.util.Arrays;

public class HotelRoomSeqList {
    private HotelRoom[] elements;
    private int size;
    private static final int DEFAULT_CAPACITY = 16;

    public HotelRoomSeqList() {
        this(DEFAULT_CAPACITY);
    }

    public HotelRoomSeqList(int capacity) {
        elements = new HotelRoom[Math.max(capacity, DEFAULT_CAPACITY)];
        size = 0;
    }

    public void add(HotelRoom room) {
        ensureCapacity();
        elements[size++] = room;
    }

    public void add(int index, HotelRoom room) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        ensureCapacity();
        System.arraycopy(elements, index, elements, index + 1, size - index);
        elements[index] = room;
        size++;
    }

    public HotelRoom get(int index) {
        checkIndex(index);
        return elements[index];
    }

    public HotelRoom set(int index, HotelRoom room) {
        checkIndex(index);
        HotelRoom old = elements[index];
        elements[index] = room;
        return old;
    }

    public HotelRoom remove(int index) {
        checkIndex(index);
        HotelRoom old = elements[index];
        int numMoved = size - index - 1;
        if (numMoved > 0) {
            System.arraycopy(elements, index + 1, elements, index, numMoved);
        }
        elements[--size] = null;
        return old;
    }

    public boolean remove(HotelRoom room) {
        for (int i = 0; i < size; i++) {
            if (elements[i] != null && elements[i].equals(room)) {
                remove(i);
                return true;
            }
        }
        return false;
    }

    public int indexOf(HotelRoom room) {
        for (int i = 0; i < size; i++) {
            if (elements[i] != null && elements[i].equals(room)) {
                return i;
            }
        }
        return -1;
    }

    public boolean contains(HotelRoom room) {
        return indexOf(room) >= 0;
    }

    public void clear() {
        Arrays.fill(elements, 0, size, null);
        size = 0;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public HotelRoom[] toArray() {
        return Arrays.copyOf(elements, size);
    }

    private void ensureCapacity() {
        if (size == elements.length) {
            int newCapacity = elements.length * 2;
            elements = Arrays.copyOf(elements, newCapacity);
        }
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
    }
}