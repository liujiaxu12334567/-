package com.project;

public class PetLinkedList {
    private Node head;
    private int length;

    private static class Node {
        Pet data;
        Node next;
        Node(Pet data) {
            this.data = data;
            this.next = null;
        }
    }

    public PetLinkedList() {
        this.head = null;
        this.length = 0;
    }

    public void add(Pet pet) {
        Node newNode = new Node(pet);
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

    public Pet get(int index) {
        if (index < 0 || index >= length) return null;
        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }

    public int getLength() { return length; }

    public Pet[] toArray() {
        Pet[] arr = new Pet[length];
        Node current = head;
        int i = 0;
        while (current != null) {
            arr[i++] = current.data;
            current = current.next;
        }
        return arr;
    }

    public void display() {
        System.out.println("\n========== 宠物列表 ==========");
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
