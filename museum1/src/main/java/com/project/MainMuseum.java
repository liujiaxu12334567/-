package com.project;

import java.util.Scanner;

public class MainMuseum {
    private static SeqList exhibitList = new SeqList();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            showMenu();
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    generateData();
                    break;
                case 2:
                    displayAll();
                    break;
                case 3:
                    selectionSortData();
                    break;
                case 4:
                    heapSortData();
                    break;
                case 5:
                    binarySearchData();
                    break;
                case 6:
                    showDesign();
                    break;
                case 0:
                    System.out.println("感谢使用博物馆展品管理系统！");
                    System.exit(0);
                default:
                    System.out.println("无效选择，请重新输入！");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n=============== 主菜单 ===============");
        System.out.println("1. 随机生成展品数据");
        System.out.println("2. 显示所有展品");
        System.out.println("3. 直接选择排序");
        System.out.println("4. 堆排序");
        System.out.println("5. 二分查找（需先排序）");
        System.out.println("6. 查看设计思路");
        System.out.println("0. 退出系统");
        System.out.println("=====================================");
        System.out.print("请选择操作: ");
    }

    private static void generateData() {
        exhibitList.clear();
        for (int i = 0; i < 10; i++) {
            exhibitList.add(Exhibit.random());
        }
        System.out.println("✓ 已生成10个随机展品数据！");
    }

    private static void displayAll() {
        if (exhibitList.size() == 0) {
            System.out.println("✗ 当前没有数据，请先生成数据！");
            return;
        }
        System.out.println("\n========== 所有展品 ==========");
        exhibitList.display();
        System.out.println("==============================\n");
    }

    private static void selectionSortData() {
        if (exhibitList.size() == 0) {
            System.out.println("✗ 当前没有数据，请先生成数据！");
            return;
        }
        Exhibit[] arr = exhibitList.toArray();
        SortUtil.selectionSort(arr, arr.length);
        exhibitList.fromArray(arr);
        System.out.println("✓ 直接选择排序完成！");
    }

    private static void heapSortData() {
        if (exhibitList.size() == 0) {
            System.out.println("✗ 当前没有数据，请先生成数据！");
            return;
        }
        Exhibit[] arr = exhibitList.toArray();
        SortUtil.heapSort(arr, arr.length);
        exhibitList.fromArray(arr);
        System.out.println("✓ 堆排序完成！");
    }

    private static void binarySearchData() {
        if (exhibitList.size() == 0) {
            System.out.println("✗ 当前没有数据，请先生成数据！");
            return;
        }

        System.out.print("请输入要查找的展品ID: ");
        int targetId = scanner.nextInt();
        scanner.nextLine();

        Exhibit[] arr = exhibitList.toArray();
        int result = SearchUtil.binarySearch(arr, arr.length, targetId);

        if (result != -1) {
            System.out.println("查找成功案例演示完成！");
        } else {
            System.out.println("查找失败案例演示完成！");
        }
    }

    private static void showDesign() {
        System.out.println("\n========== 博物馆展品管理系统设计思路 ==========");
        System.out.println("\n【1. 实体类设计】");
        System.out.println("  Exhibit类包含6个属性：");
        System.out.println("  - exhibitId: 展品ID（主关键字，10000-99999随机生成）");
        System.out.println("  - name: 展品名称");
        System.out.println("  - category: 类别");
        System.out.println("  - era: 年代");
        System.out.println("  - value: 价值(万元)");
        System.out.println("  - acquisitionYear: 收藏年份");

        System.out.println("\n【2. 数据结构】");
        System.out.println("  采用顺序表存储展品对象");
        System.out.println("  - 优点：支持随机访问，查找效率高");
        System.out.println("  - 实现：SeqList类，使用数组存储");

        System.out.println("\n【3. 排序算法】");
        System.out.println("  (1) 直接选择排序：");
        System.out.println("      - 每次选择最小元素放到前面");
        System.out.println("      - 简单直观，适合小规模数据");
        System.out.println("      - 时间复杂度：O(n²)");
        System.out.println("      - 空间复杂度：O(1)");
        System.out.println("\n  (2) 堆排序：");
        System.out.println("      - 利用堆数据结构进行排序");
        System.out.println("      - 不稳定但效率高");
        System.out.println("      - 时间复杂度：O(n log n)");
        System.out.println("      - 空间复杂度：O(1)");

        System.out.println("\n【4. 查找算法】");
        System.out.println("  二分查找：");
        System.out.println("  - 前提：数组必须已排序");
        System.out.println("  - 每次比较中间元素，缩小一半范围");
        System.out.println("  - 时间复杂度：O(log n)");
        System.out.println("  - 包含成功和失败两种情况的演示");

        System.out.println("\n【5. 系统特点】");
        System.out.println("  ✓ 随机生成10个展品数据");
        System.out.println("  ✓ 详细显示每趟排序结果");
        System.out.println("  ✓ 详细显示每次查找比较过程");
        System.out.println("  ✓ 交互式菜单操作");
        System.out.println("==============================================\n");
    }
}
