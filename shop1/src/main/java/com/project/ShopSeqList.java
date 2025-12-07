package com.project;

public class ShopSeqList {
    private ShopItem[] data;
    private int length;
    private static final int MAX_SIZE = 100;

    public ShopSeqList() {
        data = new ShopItem[MAX_SIZE];
        length = 0;
    }

    public void add(ShopItem item) {
        if (length < MAX_SIZE) {
            data[length++] = item;
        }
    }

    public ShopItem get(int index) {
        return (index >= 0 && index < length) ? data[index] : null;
    }

    public int getLength() { return length; }
    public ShopItem[] getData() { return data; }

    public void display() {
        System.out.println("\n========== 商店商品列表 ==========");
        for (int i = 0; i < length; i++) {
            System.out.println((i + 1) + ". " + data[i]);
        }
        System.out.println("==================================\n");
    }
}
