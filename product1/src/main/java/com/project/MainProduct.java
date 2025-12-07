package com.project;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;
import java.util.Scanner;

public class MainProduct {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rnd = new Random();

        ProductSeqList list = new ProductSeqList(16);
        boolean running = true;
        Product[] working = null;

        while (running) {
            System.out.println();
            System.out.println("==== 商品管理（数据结构IV大作业）====");
            System.out.println("1. 随机生成商品数据(>=10)");
            System.out.println("2. 显示当前列表");
            System.out.println("3. 直接选择排序(按商品ID升序，打印每趟)");
            System.out.println("4. 直接插入排序(按商品ID升序，打印每趟)");
            System.out.println("5. 二分查找(按商品ID，打印比较过程)");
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
                    for (int i = 0; i < n; i++) list.add(Product.random(rnd));
                    working = list.toArray();
                    System.out.println("已生成 " + n + " 条数据。");
                    break;
                }
                case "2": {
                    if (list.isEmpty()) { System.out.println("列表为空，请先生成数据。"); break; }
                    for (Product prod : list.toArray()) System.out.println(prod);
                    break;
                }
                case "3": {
                    if (list.isEmpty()) { System.out.println("列表为空，请先生成数据。"); break; }
                    working = list.toArray();
                    ProductSortUtils.selectionSort(working, Comparator.comparingInt(Product::getProductId));
                    System.out.println("排序后(按商品ID):");
                    for (Product prod : working) System.out.println(prod);
                    break;
                }
                case "4": {
                    if (list.isEmpty()) { System.out.println("列表为空，请先生成数据。"); break; }
                    working = list.toArray();
                    ProductSortUtils.insertionSort(working, Comparator.comparingInt(Product::getProductId));
                    System.out.println("排序后(按商品ID):");
                    for (Product prod : working) System.out.println(prod);
                    break;
                }
                case "5": {
                    if (list.isEmpty()) { System.out.println("列表为空，请先生成数据。"); break; }
                    // 查找前强制预排序
                    working = list.toArray();
                    ProductSortUtils.insertionSort(working, Comparator.comparingInt(Product::getProductId));
                    System.out.print("查找前的关键字序列: ");
                    System.out.println(Arrays.toString(
                            Arrays.stream(working).mapToInt(Product::getProductId).toArray()
                    ));
                    System.out.print("请输入要查找的商品ID: ");
                    String s = sc.nextLine().trim();
                    int key;
                    try { key = Integer.parseInt(s); } catch (Exception e) { System.out.println("输入非法。"); break; }
                    int idx = ProductSearchUtils.binarySearchById(working, key);
                    if (idx >= 0) System.out.println("找到: " + working[idx]);
                    else System.out.println("未找到商品ID=" + key);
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
        System.out.println("直接选择排序：每趟从未排序序列中选择最小的元素，放到已排序序列的末尾；每趟输出当前商品ID序列。");
        System.out.println("直接插入排序：从第二个元素起，将当前元素插入到前面已排序序列的正确位置；每趟输出当前商品ID序列。");
        System.out.println("—— 查找设计思路 ——");
        System.out.println("二分查找：在有序数组中，比较目标与中间元素，根据大小关系缩小查找范围（左半部分或右半部分），直到找到或范围为空；打印每次比较的对象与方向。");
    }
}
