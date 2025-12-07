package com.project;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;
import java.util.Scanner;

public class MainBook {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rnd = new Random();

        BookSeqList list = new BookSeqList(16);
        boolean running = true;
        Book[] working = null;

        while (running) {
            System.out.println();
            System.out.println("==== 图书管理（数据结构IV大作业）====");
            System.out.println("1. 随机生成图书数据(>=10)");
            System.out.println("2. 显示当前列表");
            System.out.println("3. 快速排序(按isbn升序，打印每趟)");
            System.out.println("4. 堆排序(按isbn升序，打印每趟)");
            System.out.println("5. 二分查找(按isbn，打印比较过程)");
            System.out.println("6. 打印设计思路");
            System.out.println("0. 退出");
            System.out.print("请选择: ");
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1": {
                    list.clear();
                    int n = 10;
                    System.out.print("请输入要生成的数量(>=10，默认10): ");
                    String s = sc.nextLine().trim();
                    try { if (!s.isEmpty()) n = Math.max(10, Integer.parseInt(s)); } catch (Exception ignored) {}
                    for (int i = 0; i < n; i++) list.add(Book.random(rnd));
                    working = list.toArray();
                    System.out.println("已生成 " + n + " 条数据。");
                    break;
                }
                case "2": {
                    if (list.isEmpty()) { System.out.println("列表为空，请先生成数据。"); break; }
                    for (Book book : list.toArray()) System.out.println(book);
                    break;
                }
                case "3": {
                    if (list.isEmpty()) { System.out.println("列表为空，请先生成数据。"); break; }
                    working = list.toArray();
                    BookSortUtils.quickSort(working, Comparator.comparingInt(Book::getIsbn));
                    System.out.println("排序后(按isbn):");
                    for (Book book : working) System.out.println(book);
                    break;
                }
                case "4": {
                    if (list.isEmpty()) { System.out.println("列表为空，请先生成数据。"); break; }
                    working = list.toArray();
                    BookSortUtils.heapSort(working, Comparator.comparingInt(Book::getIsbn));
                    System.out.println("排序后(按isbn):");
                    for (Book book : working) System.out.println(book);
                    break;
                }
                case "5": {
                    if (list.isEmpty()) { System.out.println("列表为空，请先生成数据。"); break; }
                    // 查找前强制预排序
                    working = list.toArray();
                    BookSortUtils.quickSort(working, Comparator.comparingInt(Book::getIsbn));
                    System.out.print("查找前的关键字序列: ");
                    System.out.println(Arrays.toString(
                            Arrays.stream(working).mapToInt(Book::getIsbn).toArray()
                    ));
                    System.out.print("请输入要查找的isbn: ");
                    String s = sc.nextLine().trim();
                    int key;
                    try { key = Integer.parseInt(s); } catch (Exception e) { System.out.println("输入非法。"); break; }
                    int idx = BookSearchUtils.binarySearchByIsbn(working, key);
                    if (idx >= 0) System.out.println("找到: " + working[idx]);
                    else System.out.println("未找到isbn=" + key);
                    break;
                }
                case "6": {
                    printDesignNotes();
                    break;
                }
                case "0": running = false; break;
                default: System.out.println("无效选择。");
            }
        }
        sc.close();
    }

    private static void printDesignNotes() {
        System.out.println("—— 排序设计思路 ——");
        System.out.println("快速排序：选择基准元素(pivot)，将小于pivot的放左边，大于的放右边，递归处理左右子数组；每次划分后输出当前isbn序列。");
        System.out.println("堆排序：先建立大顶堆，然后将堆顶元素与末尾元素交换，调整剩余元素为大顶堆，重复此过程；每趟输出当前isbn序列。");
        System.out.println("—— 查找设计思路 ——");
        System.out.println("二分查找：在有序数组中，比较目标与中间元素，根据大小关系缩小查找范围（左半部分或右半部分），直到找到或范围为空；打印每次比较的对象与方向。");
    }
}
