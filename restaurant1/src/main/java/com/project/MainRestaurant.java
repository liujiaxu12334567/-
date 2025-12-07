package com.project;

import java.util.Random;
import java.util.Scanner;

public class MainRestaurant {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        RestaurantLinkedList list = new RestaurantLinkedList();
        Random rnd = new Random();

        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║    餐厅管理系统 - 数据结构大作业       ║");
        System.out.println("║        Restaurant Management           ║");
        System.out.println("╚════════════════════════════════════════╝");

        while (true) {
            System.out.println("\n=============== 主菜单 ===============");
            System.out.println("1. 随机生成餐厅数据");
            System.out.println("2. 显示所有餐厅");
            System.out.println("3. 快速排序");
            System.out.println("4. 直接选择排序");
            System.out.println("5. 插值查找（需先排序）");
            System.out.println("6. 查看设计思路");
            System.out.println("0. 退出系统");
            System.out.println("=====================================");
            System.out.print("请选择操作: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("请输入要生成的餐厅数量 (建议10-20): ");
                    int count = scanner.nextInt();
                    list = new RestaurantLinkedList();
                    for (int i = 0; i < count; i++) {
                        list.add(Restaurant.random(rnd));
                    }
                    System.out.println("✓ 成功生成 " + count + " 个餐厅数据！");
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
                        Restaurant[] arr = list.toArray();
                        RestaurantSortUtils.quickSort(arr, 0, arr.length - 1, true);
                        System.out.println("✓ 排序完成！");
                    }
                    break;

                case 4:
                    if (list.getLength() == 0) {
                        System.out.println("✗ 数据为空，请先生成数据！");
                    } else {
                        Restaurant[] arr = list.toArray();
                        RestaurantSortUtils.selectionSort(arr, arr.length);
                        System.out.println("✓ 排序完成！");
                    }
                    break;

                case 5:
                    if (list.getLength() == 0) {
                        System.out.println("✗ 数据为空，请先生成数据！");
                    } else {
                        Restaurant[] arr = list.toArray();
                        RestaurantSortUtils.quickSort(arr, 0, arr.length - 1, false);

                        System.out.print("请输入要查找的餐厅ID: ");
                        int targetId = scanner.nextInt();
                        RestaurantSearchUtils.interpolationSearch(arr, arr.length, targetId);
                    }
                    break;

                case 6:
                    printDesignIdea();
                    break;

                case 0:
                    System.out.println("\n感谢使用餐厅管理系统！再见！");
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
        System.out.println("  类名: Restaurant");
        System.out.println("  属性: restaurantId(餐厅ID-主关键字), name(名称)");
        System.out.println("        cuisine(菜系), location(位置)");
        System.out.println("        rating(评分), capacity(容量)");
        System.out.println("  主关键字: restaurantId (10000-99999)");
        
        System.out.println("\n【2. 数据结构】");
        System.out.println("  结构: 单链表 (RestaurantLinkedList)");
        System.out.println("  优点: 动态分配内存，插入删除方便");
        
        System.out.println("\n【3. 排序算法】");
        System.out.println("  算法1: 快速排序");
        System.out.println("    - 时间复杂度: 平均O(n log n)，最坏O(n²)");
        System.out.println("    - 空间复杂度: O(log n)");
        System.out.println("    - 稳定性: 不稳定");
        System.out.println("  算法2: 直接选择排序");
        System.out.println("    - 时间复杂度: O(n²)");
        System.out.println("    - 空间复杂度: O(1)");
        System.out.println("    - 稳定性: 不稳定");
        
        System.out.println("\n【4. 查找算法】");
        System.out.println("  算法: 插值查找");
        System.out.println("    - 前提条件: 数组必须有序且分布均匀");
        System.out.println("    - 时间复杂度: 平均O(log log n)");
        System.out.println("    - 空间复杂度: O(1)");
        System.out.println("    - 适用场景: 均匀分布的有序数组");
        System.out.println("\n══════════════════════════════════════════════════\n");
    }
}
