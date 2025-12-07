package com.project;

public class LibrarySeqList {
    private LibraryBook[] data;
    private int length;
    private static final int MAX_SIZE = 100;

    public LibrarySeqList() {
        data = new LibraryBook[MAX_SIZE];
        length = 0;
    }

    public void add(LibraryBook book) {
        if (length < MAX_SIZE) {
            data[length++] = book;
        }
    }

    public LibraryBook get(int index) {
        if (index >= 0 && index < length) {
            return data[index];
        }
        return null;
    }

    public int getLength() {
        return length;
    }

    public LibraryBook[] getData() {
        return data;
    }

    public void display() {
        System.out.println("\n========== 图书列表 ==========");
        for (int i = 0; i < length; i++) {
            System.out.println((i + 1) + ". " + data[i]);
        }
        System.out.println("==============================\n");
    }
}
