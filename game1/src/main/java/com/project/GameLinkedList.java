package com.project;

public class GameLinkedList {
    private Node head;
    private int length;

    private static class Node {
        Game data;
        Node next;
        Node(Game data) {
            this.data = data;
            this.next = null;
        }
    }

    public GameLinkedList() {
        this.head = null;
        this.length = 0;
    }

    public void add(Game game) {
        Node newNode = new Node(game);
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

    public Game get(int index) {
        if (index < 0 || index >= length) return null;
        Node current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }

    public int getLength() { return length; }

    public Game[] toArray() {
        Game[] arr = new Game[length];
        Node current = head;
        int i = 0;
        while (current != null) {
            arr[i++] = current.data;
            current = current.next;
        }
        return arr;
    }

    public void display() {
        System.out.println("\n========== 游戏列表 ==========");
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
