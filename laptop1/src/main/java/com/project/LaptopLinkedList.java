package com.project;

public class LaptopLinkedList {
    private Node head;
    private int length;

    private static class Node {
        Laptop data;
        Node next;
        Node(Laptop data) {
            this.data = data;
            this.next = null;
        }
    }

    public LaptopLinkedList() {
        this.head = null;
        this.length = 0;
    }

    public void add(Laptop laptop) {
        Node newNode = new Node(laptop);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        length++;
    }

    public Laptop get(int index) {
        if (index < 0 || index >= length) return null;
        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }

    public int getLength() { return length; }

    public Laptop[] toArray() {
        Laptop[] arr = new Laptop[length];
        Node current = head;
        int i = 0;
        while (current != null) {
            arr[i++] = current.data;
            current = current.next;
        }
        return arr;
    }

    public void display() {
        System.out.println("\n========== 笔记本电脑列表 ==========");
        Node current = head;
        int i = 1;
        while (current != null) {
            System.out.println(i + ". " + current.data);
            current = current.next;
            i++;
        }
        System.out.println("====================================\n");
    }
}
