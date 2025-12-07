package com.project;

import java.util.Random;
import java.util.Scanner;

public class MainLibrary {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LibrarySeqList list = new LibrarySeqList();
        Random rnd = new Random();

        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║    图书馆管理系统 - 数据结构大作业     ║");
        System.out.println("║         Library Management             ║");
        System.out.println("╚════════════════════════════════════════╝");

        while (true) {
            System.out.println("\n=============== 主菜单 ===============");
            System.out.println("1. 随机生成图书数据");
            System.out.println("2. 显示所有图书");
            System.out.println("3. 希尔排序");
            System.out.println("4. 归并排序");
            System.out.println("5. 斐波那契查找（需先排序）");
            System.out.println("6. 查看设计思路");
            System.out.println("0. 退出系统");
            System.out.println("=====================================");
            System.out.print("请选择操作: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("请输入要生成的图书数量 (建议10-20): ");
                    int count = scanner.nextInt();
                    list = new LibrarySeqList();
                    for (int i = 0; i < count; i++) {
                        list.add(LibraryBook.random(rnd));
                    }
                    System.out.println("✓ 成功生成 " + count + " 个图书数据！");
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
                        LibraryBook[] arr = new LibraryBook[list.getLength()];
                        for (int i = 0; i < list.getLength(); i++) {
                            arr[i] = list.get(i);
                        }
                        LibrarySortUtils.shellSort(arr, list.getLength());
                        System.out.println("✓ 排序完成！");
                    }
                    break;

                case 4:
                    if (list.getLength() == 0) {
                        System.out.println("✗ 数据为空，请先生成数据！");
                    } else {
                        LibraryBook[] arr = new LibraryBook[list.getLength()];
                        for (int i = 0; i < list.getLength(); i++) {
                            arr[i] = list.get(i);
                        }
                        LibrarySortUtils.mergeSort(arr, 0, arr.length - 1, true);
                        System.out.println("✓ 排序完成！");
                    }
                    break;

                case 5:
                    if (list.getLength() == 0) {
                        System.out.println("✗ 数据为空，请先生成数据！");
                    } else {
                        LibraryBook[] arr = new LibraryBook[list.getLength()];
                        for (int i = 0; i < list.getLength(); i++) {
                            arr[i] = list.get(i);
                        }
                        LibrarySortUtils.shellSort(arr, list.getLength());

                        System.out.print("请输入要查找的图书ID: ");
                        int targetId = scanner.nextInt();
                        LibrarySearchUtils.fibonacciSearch(arr, arr.length, targetId);
                    }
                    break;

                case 6:
                    printDesignIdea();
                    break;

                case 0:
                    System.out.println("\n感谢使用图书馆管理系统！再见！");
                    scanner.close();
                    return;

                default:
                    System.out.println("✗ 无效选择，请重新输入！");
            }
        }
    }

    private static void printDesignIdea() {
        System.out.println("\n╔════════════════════════════════════════════════╗");
        System.out.println("║              系统设计思路                       ║");
        System.out.println("╚════════════════════════════════════════════════╝");
        System.out.println("\n【1. 实体类设计】");
        System.out.println("  类名: LibraryBook");
        System.out.println("  属性: bookId(图书ID-主关键字), title(书名)");
        System.out.println("        author(作者), isbn(ISBN号)");
        System.out.println("        copies(馆藏数量), publishYear(出版年份)");
        System.out.println("  主关键字: bookId (1000-9999)");
        
        System.out.println("\n【2. 数据结构】");
        System.out.println("  结构: 顺序表 (LibrarySeqList)");
        System.out.println("  优点: 支持随机访问，适合批量操作");
        
        System.out.println("\n【3. 排序算法】");
        System.out.println("  算法1: 希尔排序");
        System.out.println("    - 时间复杂度: O(n^1.3)~O(n²)");
        System.out.println("    - 空间复杂度: O(1)");
        System.out.println("    - 稳定性: 不稳定");
        System.out.println("  算法2: 归并排序");
        System.out.println("    - 时间复杂度: O(n log n)");
        System.out.println("    - 空间复杂度: O(n)");
        System.out.println("    - 稳定性: 稳定");
        
        System.out.println("\n【4. 查找算法】");
        System.out.println("  算法: 斐波那契查找");
        System.out.println("    - 前提条件: 数组必须有序");
        System.out.println("    - 时间复杂度: O(log n)");
        System.out.println("    - 空间复杂度: O(1)");
        System.out.println("    - 适用场景: 大数据量有序数组查找");
        System.out.println("\n══════════════════════════════════════════════════\n");
    }
}
