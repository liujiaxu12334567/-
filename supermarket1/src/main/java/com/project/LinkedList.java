package com.project;

public class LinkedList {
    private Node head;
    private int size;

    private class Node {
        Product data;
        Node next;

        Node(Product data) {
            this.data = data;
        }
    }

    public LinkedList() {
        this.head = null;
        this.size = 0;
    }

    public void add(Product product) {
        Node newNode = new Node(product);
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

    public Product get(int index) {
        if (index < 0 || index >= size) {
            return null;
        }
        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }

    public void set(int index, Product product) {
        if (index < 0 || index >= size) {
            return;
        }
        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        current.data = product;
    }

    public int size() {
        return size;
    }

    public Product[] toArray() {
        Product[] arr = new Product[size];
        Node current = head;
        for (int i = 0; i < size; i++) {
            arr[i] = current.data;
            current = current.next;
        }
        return arr;
    }

    public void fromArray(Product[] arr) {
        head = null;
        size = 0;
        for (Product product : arr) {
            add(product);
        }
    }

    public void display() {
        Node current = head;
        int index = 0;
        while (current != null) {
            System.out.println("[" + index + "] " + current.data);
            current = current.next;
            index++;
        }
    }
}
