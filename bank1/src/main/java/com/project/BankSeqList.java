package com.project;

public class BankSeqList {
    private BankAccount[] data;
    private int length;
    private static final int MAX_SIZE = 100;

    public BankSeqList() {
        data = new BankAccount[MAX_SIZE];
        length = 0;
    }

    public void add(BankAccount account) {
        if (length < MAX_SIZE) {
            data[length++] = account;
        }
    }

    public BankAccount get(int index) {
        return (index >= 0 && index < length) ? data[index] : null;
    }

    public int getLength() { return length; }
    public BankAccount[] getData() { return data; }

    public void display() {
        System.out.println("\n========== 银行账户列表 ==========");
        for (int i = 0; i < length; i++) {
            System.out.println((i + 1) + ". " + data[i]);
        }
        System.out.println("==================================\n");
    }
}
