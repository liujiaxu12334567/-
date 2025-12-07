package com.project;

import java.util.Arrays;

public class CarSeqList {
    private Car[] elements;
    private int size;
    private static final int DEFAULT_CAPACITY = 16;

    public CarSeqList() {
        this(DEFAULT_CAPACITY);
    }

    public CarSeqList(int capacity) {
        elements = new Car[Math.max(capacity, DEFAULT_CAPACITY)];
        size = 0;
    }

    public void add(Car car) {
        ensureCapacity();
        elements[size++] = car;
    }

    public void add(int index, Car car) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        ensureCapacity();
        System.arraycopy(elements, index, elements, index + 1, size - index);
        elements[index] = car;
        size++;
    }

    public Car get(int index) {
        checkIndex(index);
        return elements[index];
    }

    public Car set(int index, Car car) {
        checkIndex(index);
        Car old = elements[index];
        elements[index] = car;
        return old;
    }

    public Car remove(int index) {
        checkIndex(index);
        Car old = elements[index];
        int numMoved = size - index - 1;
        if (numMoved > 0) {
            System.arraycopy(elements, index + 1, elements, index, numMoved);
        }
        elements[--size] = null;
        return old;
    }

    public boolean remove(Car car) {
        for (int i = 0; i < size; i++) {
            if (elements[i] != null && elements[i].equals(car)) {
                remove(i);
                return true;
            }
        }
        return false;
    }

    public int indexOf(Car car) {
        for (int i = 0; i < size; i++) {
            if (elements[i] != null && elements[i].equals(car)) {
                return i;
            }
        }
        return -1;
    }

    public boolean contains(Car car) {
        return indexOf(car) >= 0;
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

    public Car[] toArray() {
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