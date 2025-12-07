package com.project;

/**
 * 单链表数据结构
 */
public class LinkedList {
    private Node head;
    private int size;

    private class Node {
        Warehouse data;
        Node next;

        Node(Warehouse data) {
            this.data = data;
            this.next = null;
        }
    }

    public LinkedList() {
        this.head = null;
        this.size = 0;
    }

    public void add(Warehouse warehouse) {
        Node newNode = new Node(warehouse);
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

    public Warehouse get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("索引越界: " + index);
        }
        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }

    public void set(int index, Warehouse warehouse) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("索引越界: " + index);
        }
        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        current.data = warehouse;
    }

    public int size() {
        return size;
    }

    public Warehouse[] toArray() {
        Warehouse[] arr = new Warehouse[size];
        Node current = head;
        for (int i = 0; i < size; i++) {
            arr[i] = current.data;
            current = current.next;
        }
        return arr;
    }

    public void fromArray(Warehouse[] arr) {
        head = null;
        size = 0;
        for (Warehouse w : arr) {
            add(w);
        }
    }

    public void display() {
        System.out.println("\n========== 当前所有仓库数据 ==========");
        Node current = head;
        int index = 1;
        while (current != null) {
            System.out.println(index + ". " + current.data);
            current = current.next;
            index++;
        }
        System.out.println("总计: " + size + " 条记录\n");
    }
}
