package com.project;

import java.util.Random;
import java.util.Scanner;

public class MainHotel {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HotelLinkedList list = new HotelLinkedList();
        Random rnd = new Random();

        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║    酒店管理系统 - 数据结构大作业       ║");
        System.out.println("║          Hotel Management              ║");
        System.out.println("╚════════════════════════════════════════╝");

        while (true) {
            System.out.println("\n=============== 主菜单 ===============");
            System.out.println("1. 随机生成酒店数据");
            System.out.println("2. 显示所有酒店");
            System.out.println("3. 堆排序");
            System.out.println("4. 快速排序");
            System.out.println("5. 二分查找（需先排序）");
            System.out.println("6. 查看设计思路");
            System.out.println("0. 退出系统");
            System.out.println("=====================================");
            System.out.print("请选择操作: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("请输入要生成的酒店数量 (建议10-20): ");
                    int count = scanner.nextInt();
                    list = new HotelLinkedList();
                    for (int i = 0; i < count; i++) {
                        list.add(Hotel.random(rnd));
                    }
                    System.out.println("✓ 成功生成 " + count + " 个酒店数据！");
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
                        Hotel[] arr = list.toArray();
                        HotelSortUtils.heapSort(arr, arr.length);
                        System.out.println("✓ 排序完成！");
                    }
                    break;

                case 4:
                    if (list.getLength() == 0) {
                        System.out.println("✗ 数据为空，请先生成数据！");
                    } else {
                        Hotel[] arr = list.toArray();
                        HotelSortUtils.quickSort(arr, 0, arr.length - 1, true);
                        System.out.println("✓ 排序完成！");
                    }
                    break;

                case 5:
                    if (list.getLength() == 0) {
                        System.out.println("✗ 数据为空，请先生成数据！");
                    } else {
                        Hotel[] arr = list.toArray();
                        HotelSortUtils.quickSort(arr, 0, arr.length - 1, false);

                        System.out.print("请输入要查找的酒店ID: ");
                        int targetId = scanner.nextInt();
                        HotelSearchUtils.binarySearch(arr, arr.length, targetId);
                    }
                    break;

                case 6:
                    printDesignIdea();
                    break;

                case 0:
                    System.out.println("\n感谢使用酒店管理系统！再见！");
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
        System.out.println("  类名: Hotel");
        System.out.println("  属性: hotelId(酒店ID-主关键字), name(名称)");
        System.out.println("        location(位置), rooms(房间数)");
        System.out.println("        rating(评分), starLevel(星级)");
        System.out.println("  主关键字: hotelId (10000-99999)");
        
        System.out.println("\n【2. 数据结构】");
        System.out.println("  结构: 单链表 (HotelLinkedList)");
        System.out.println("  优点: 动态内存分配，灵活高效");
        
        System.out.println("\n【3. 排序算法】");
        System.out.println("  算法1: 堆排序");
        System.out.println("    - 时间复杂度: O(n log n)");
        System.out.println("    - 空间复杂度: O(1)");
        System.out.println("    - 稳定性: 不稳定");
        System.out.println("  算法2: 快速排序");
        System.out.println("    - 时间复杂度: 平均O(n log n)");
        System.out.println("    - 空间复杂度: O(log n)");
        System.out.println("    - 稳定性: 不稳定");
        
        System.out.println("\n【4. 查找算法】");
        System.out.println("  算法: 二分查找");
        System.out.println("    - 前提条件: 数组必须有序");
        System.out.println("    - 时间复杂度: O(log n)");
        System.out.println("    - 空间复杂度: O(1)");
        System.out.println("    - 适用场景: 有序数组的快速查找");
        System.out.println("\n══════════════════════════════════════════════════\n");
    }
}
