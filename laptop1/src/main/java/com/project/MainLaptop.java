package com.project;

import java.util.Random;
import java.util.Scanner;

public class MainLaptop {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LaptopLinkedList list = new LaptopLinkedList();
        Random rnd = new Random();

        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║  笔记本电脑管理系统 - 数据结构大作业   ║");
        System.out.println("║         Laptop Management              ║");
        System.out.println("╚════════════════════════════════════════╝");

        while (true) {
            System.out.println("\n=============== 主菜单 ===============");
            System.out.println("1. 随机生成笔记本数据");
            System.out.println("2. 显示所有笔记本");
            System.out.println("3. 归并排序");
            System.out.println("4. 直接插入排序");
            System.out.println("5. 插值查找（需先排序）");
            System.out.println("6. 查看设计思路");
            System.out.println("0. 退出系统");
            System.out.println("=====================================");
            System.out.print("请选择操作: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("请输入要生成的笔记本数量 (建议10-20): ");
                    int count = scanner.nextInt();
                    list = new LaptopLinkedList();
                    for (int i = 0; i < count; i++) {
                        list.add(Laptop.random(rnd));
                    }
                    System.out.println("✓ 成功生成 " + count + " 个笔记本数据！");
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
                        Laptop[] arr = list.toArray();
                        LaptopSortUtils.mergeSort(arr, 0, arr.length - 1, true);
                        System.out.println("✓ 排序完成！");
                    }
                    break;

                case 4:
                    if (list.getLength() == 0) {
                        System.out.println("✗ 数据为空，请先生成数据！");
                    } else {
                        Laptop[] arr = list.toArray();
                        LaptopSortUtils.insertionSort(arr, arr.length);
                        System.out.println("✓ 排序完成！");
                    }
                    break;

                case 5:
                    if (list.getLength() == 0) {
                        System.out.println("✗ 数据为空，请先生成数据！");
                    } else {
                        Laptop[] arr = list.toArray();
                        LaptopSortUtils.mergeSort(arr, 0, arr.length - 1, false);
                        System.out.print("请输入要查找的笔记本ID: ");
                        int targetId = scanner.nextInt();
                        LaptopSearchUtils.interpolationSearch(arr, arr.length, targetId);
                    }
                    break;

                case 6:
                    System.out.println("\n【系统设计思路】");
                    System.out.println("实体类: Laptop (laptopId, brand, model, cpu, price, releaseYear)");
                    System.out.println("数据结构: 单链表");
                    System.out.println("排序算法: 归并排序、直接插入排序");
                    System.out.println("查找算法: 插值查找\n");
                    break;

                case 0:
                    System.out.println("\n感谢使用笔记本电脑管理系统！再见！");
                    scanner.close();
                    return;

                default:
                    System.out.println("✗ 无效选择，请重新输入！");
            }
        }
    }
}




