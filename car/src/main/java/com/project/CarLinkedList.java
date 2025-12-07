package com.project;

public class CarLinkedList {
    private static class Node {
        Car data;
        Node next;

        Node(Car data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;
    private int size;

    public CarLinkedList() {
        this.head = null;
        this.size = 0;
    }

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    public void add(Car c) {
        Node newNode = new Node(c);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
    }

    public Car get(int index) {
        rangeCheck(index);
        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }

    public void set(int index, Car c) {
        rangeCheck(index);
        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        current.data = c;
    }

    public Car[] toArray() {
        Car[] arr = new Car[size];
        Node current = head;
        int i = 0;
        while (current != null) {
            arr[i++] = current.data;
            current = current.next;
        }
        return arr;
    }

    public void clear() {
        head = null;
        size = 0;
    }

    public void fromArray(Car[] arr) {
        clear();
        for (Car c : arr) {
            add(c);
        }
    }

    private void rangeCheck(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
    }
}
