package com.project;

public class TrainLinkedList {
    private Node head;
    private int length;

    private static class Node {
        TrainTicket data;
        Node next;
        Node(TrainTicket data) {
            this.data = data;
            this.next = null;
        }
    }

    public TrainLinkedList() {
        this.head = null;
        this.length = 0;
    }

    public void add(TrainTicket ticket) {
        Node newNode = new Node(ticket);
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

    public TrainTicket get(int index) {
        if (index < 0 || index >= length) return null;
        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }

    public int getLength() { return length; }

    public TrainTicket[] toArray() {
        TrainTicket[] arr = new TrainTicket[length];
        Node current = head;
        int i = 0;
        while (current != null) {
            arr[i++] = current.data;
            current = current.next;
        }
        return arr;
    }

    public void display() {
        System.out.println("\n========== 火车票列表 ==========");
        Node current = head;
        int i = 1;
        while (current != null) {
            System.out.println(i + ". " + current.data);
            current = current.next;
            i++;
        }
        System.out.println("================================\n");
    }
}
