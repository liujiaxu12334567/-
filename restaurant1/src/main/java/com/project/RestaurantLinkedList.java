package com.project;

public class RestaurantLinkedList {
    private Node head;
    private int length;

    private static class Node {
        Restaurant data;
        Node next;

        Node(Restaurant data) {
            this.data = data;
            this.next = null;
        }
    }

    public RestaurantLinkedList() {
        this.head = null;
        this.length = 0;
    }

    public void add(Restaurant restaurant) {
        Node newNode = new Node(restaurant);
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

    public Restaurant get(int index) {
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

    public Restaurant[] toArray() {
        Restaurant[] arr = new Restaurant[length];
        Node current = head;
        int i = 0;
        while (current != null) {
            arr[i++] = current.data;
            current = current.next;
        }
        return arr;
    }

    public void display() {
        System.out.println("\n========== 餐厅列表 ==========");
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
