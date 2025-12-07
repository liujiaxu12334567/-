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
            System.out.println("==== 商品管理系统（数据结构IV大作业）====");
            System.out.println("1. 随机生成商品数据(>=10)");
            System.out.println("2. 显示当前列表");
            System.out.println("3. 直接选择排序(按商品编号升序，打印每趟)");
            System.out.println("4. 希尔排序(按商品编号升序，打印每趟)");
            System.out.println("5. 斐波那契查找(按商品编号，打印比较过程)");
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
                    for (Product product : list.toArray()) System.out.println(product);
                    break;
                }
                case "3": {
                    if (list.isEmpty()) { System.out.println("列表为空，请先生成数据。"); break; }
                    working = list.toArray();
                    ProductSortUtils.directSelectSort(working, Comparator.comparingInt(Product::getProductId));
                    System.out.println("排序后(按商品编号):");
                    for (Product product : working) System.out.println(product);
                    break;
                }
                case "4": {
                    if (list.isEmpty()) { System.out.println("列表为空，请先生成数据。"); break; }
                    working = list.toArray();
                    ProductSortUtils.shellSort(working, Comparator.comparingInt(Product::getProductId));
                    System.out.println("排序后(按商品编号):");
                    for (Product product : working) System.out.println(product);
                    break;
                }
                case "5": {
                    if (list.isEmpty()) { System.out.println("列表为空，请先生成数据。"); break; }
                    // 查找前强制预排序
                    working = list.toArray();
                    ProductSortUtils.directSelectSort(working, Comparator.comparingInt(Product::getProductId));
                    System.out.print("查找前的关键字序列: ");
                    System.out.println(Arrays.toString(
                            Arrays.stream(working).mapToInt(Product::getProductId).toArray()
                    ));
                    System.out.print("请输入要查找的商品编号: ");
                    String s = sc.nextLine().trim();
                    int key;
                    try { key = Integer.parseInt(s); } catch (Exception e) { System.out.println("输入非法。"); break; }
                    int idx = ProductSearchUtils.fibonacciSearchByProductId(working, key);
                    if (idx >= 0) System.out.println("找到: " + working[idx]);
                    else System.out.println("未找到productId=" + key);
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
        System.out.println("直接选择排序：每次从未排序部分选择最小元素，与未排序部分的第一个元素交换，每趟输出当前商品编号序列。");
        System.out.println("希尔排序：将数组分成若干子序列分别进行插入排序，逐渐减小增量，直到增量为1完成最后一次插入排序，每趟输出当前商品编号序列。");
        System.out.println("—— 查找设计思路 ——");
        System.out.println("斐波那契查找：利用斐波那契数列分割有序数组，根据比较结果缩小查找范围，直到找到或范围为空；打印每次比较的对象与方向。");
    }
}