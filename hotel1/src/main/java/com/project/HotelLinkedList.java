package com.project;

public class HotelLinkedList {
    private Node head;
    private int length;

    private static class Node {
        Hotel data;
        Node next;

        Node(Hotel data) {
            this.data = data;
            this.next = null;
        }
    }

    public HotelLinkedList() {
        this.head = null;
        this.length = 0;
    }

    public void add(Hotel hotel) {
        Node newNode = new Node(hotel);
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

    public Hotel get(int index) {
        if (index < 0 || index >= length) {
            return null;
        }
        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }

    public int getLength() {
        return length;
    }

    public Node getHead() {
        return head;
    }

    public void setHead(Node head) {
        this.head = head;
    }

    public Hotel[] toArray() {
        Hotel[] arr = new Hotel[length];
        Node current = head;
        int i = 0;
        while (current != null) {
            arr[i++] = current.data;
            current = current.next;
        }
        return arr;
    }

    public void display() {
        System.out.println("\n========== 酒店列表 ==========");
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
