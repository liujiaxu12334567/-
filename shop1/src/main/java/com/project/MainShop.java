package com.project;

import java.util.Random;
import java.util.Scanner;

public class MainShop {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ShopSeqList list = new ShopSeqList();
        Random rnd = new Random();

        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║   零售商店管理系统 - 数据结构大作业    ║");
        System.out.println("║          Shop Management               ║");
        System.out.println("╚════════════════════════════════════════╝");

        while (true) {
            System.out.println("\n=============== 主菜单 ===============");
            System.out.println("1. 随机生成商品数据");
            System.out.println("2. 显示所有商品");
            System.out.println("3. 快速排序");
            System.out.println("4. 冒泡排序");
            System.out.println("5. 斐波那契查找（需先排序）");
            System.out.println("6. 查看设计思路");
            System.out.println("0. 退出系统");
            System.out.println("=====================================");
            System.out.print("请选择操作: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("请输入要生成的商品数量 (建议10-20): ");
                    int count = scanner.nextInt();
                    list = new ShopSeqList();
                    for (int i = 0; i < count; i++) {
                        list.add(ShopItem.random(rnd));
                    }
                    System.out.println("✓ 成功生成 " + count + " 个商品数据！");
                    break;

                case 2:
                    if (list.getLength() == 0) {
                        System.out.println("✗ 数据为空，请先生成数据！");
                    } else {
                        list.display();
                    }
                    break;

                case 3:
                    if (list.getLength() == 0) {
                        System.out.println("✗ 数据为空，请先生成数据！");
                    } else {
                        ShopItem[] arr = new ShopItem[list.getLength()];
                        for (int i = 0; i < list.getLength(); i++) {
                            arr[i] = list.get(i);
                        }
                        ShopSortUtils.quickSort(arr, 0, arr.length - 1, true);
                        System.out.println("✓ 排序完成！");
                    }
                    break;

                case 4:
                    if (list.getLength() == 0) {
                        System.out.println("✗ 数据为空，请先生成数据！");
                    } else {
                        ShopItem[] arr = new ShopItem[list.getLength()];
                        for (int i = 0; i < list.getLength(); i++) {
                            arr[i] = list.get(i);
                        }
                        ShopSortUtils.bubbleSort(arr, arr.length);
                        System.out.println("✓ 排序完成！");
                    }
                    break;

                case 5:
                    if (list.getLength() == 0) {
                        System.out.println("✗ 数据为空，请先生成数据！");
                    } else {
                        ShopItem[] arr = new ShopItem[list.getLength()];
                        for (int i = 0; i < list.getLength(); i++) {
                            arr[i] = list.get(i);
                        }
                        ShopSortUtils.quickSort(arr, 0, arr.length - 1, false);
                        System.out.print("请输入要查找的商品ID: ");
                        int targetId = scanner.nextInt();
                        ShopSearchUtils.fibonacciSearch(arr, arr.length, targetId);
                    }
                    break;

                case 6:
                    System.out.println("\n【系统设计思路】");
                    System.out.println("实体类: ShopItem (itemId, name, category, brand, price, stock)");
                    System.out.println("数据结构: 顺序表");
                    System.out.println("排序算法: 快速排序、冒泡排序");
                    System.out.println("查找算法: 斐波那契查找\n");
                    break;

                case 0:
                    System.out.println("\n感谢使用零售商店管理系统！再见！");
                    scanner.close();
                    return;

                default:
                    System.out.println("✗ 无效选择，请重新输入！");
            }
        }
    }
}
