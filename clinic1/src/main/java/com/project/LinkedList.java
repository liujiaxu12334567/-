package com.project;

public class LinkedList {
    private Node head;
    private int size;

    private class Node {
        Appointment data;
        Node next;

        Node(Appointment data) {
            this.data = data;
        }
    }

    public LinkedList() {
        this.head = null;
        this.size = 0;
    }

    public void add(Appointment appointment) {
        Node newNode = new Node(appointment);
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

    public Appointment get(int index) {
        if (index < 0 || index >= size) {
            return null;
        }
        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }

    public void set(int index, Appointment appointment) {
        if (index < 0 || index >= size) {
            return;
        }
        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        current.data = appointment;
    }

    public int size() {
        return size;
    }

    public Appointment[] toArray() {
        Appointment[] arr = new Appointment[size];
        Node current = head;
        for (int i = 0; i < size; i++) {
            arr[i] = current.data;
            current = current.next;
        }
        return arr;
    }

    public void fromArray(Appointment[] arr) {
        head = null;
        size = 0;
        for (Appointment appointment : arr) {
            add(appointment);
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

    public void clear() {
        head = null;
        size = 0;
    }
}
