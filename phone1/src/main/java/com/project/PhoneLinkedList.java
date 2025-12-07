package com.project;

public class PhoneLinkedList {
    private Node head;
    private int length;

    private static class Node {
        Phone data;
        Node next;
        Node(Phone data) {
            this.data = data;
            this.next = null;
        }
    }

    public PhoneLinkedList() {
        this.head = null;
        this.length = 0;
    }

    public void add(Phone phone) {
        Node newNode = new Node(phone);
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

    public Phone get(int index) {
        if (index < 0 || index >= length) return null;
        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }

    public int getLength() { return length; }

    public Phone[] toArray() {
        Phone[] arr = new Phone[length];
        Node current = head;
        int i = 0;
        while (current != null) {
            arr[i++] = current.data;
            current = current.next;
        }
        return arr;
    }

    public void display() {
        System.out.println("\n========== 手机列表 ==========");
        Node current = head;
        int i = 1;
        while (current != null) {
            System.out.println(i + ". " + current.data);
            current = current.next;
            i++;
        }
        System.out.println("==============================\n");
    }
}
