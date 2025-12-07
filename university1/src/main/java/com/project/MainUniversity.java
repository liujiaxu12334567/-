package com.project;

import java.util.Scanner;

public class MainUniversity {
    private static SeqList courseList = new SeqList();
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
                    bubbleSortData();
                    break;
                case 4:
                    shellSortData();
                    break;
                case 5:
                    fibonacciSearchData();
                    break;
                case 6:
                    showDesign();
                    break;
                case 0:
                    System.out.println("感谢使用大学课程管理系统！");
                    System.exit(0);
                default:
                    System.out.println("无效选择，请重新输入！");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n=============== 主菜单 ===============");
        System.out.println("1. 随机生成课程数据");
        System.out.println("2. 显示所有课程");
        System.out.println("3. 冒泡排序");
        System.out.println("4. 希尔排序");
        System.out.println("5. 斐波那契查找（需先排序）");
        System.out.println("6. 查看设计思路");
        System.out.println("0. 退出系统");
        System.out.println("=====================================");
        System.out.print("请选择操作: ");
    }

    private static void generateData() {
        courseList.clear();
        for (int i = 0; i < 10; i++) {
            courseList.add(Course.random());
        }
        System.out.println("✓ 已生成10个随机课程数据！");
    }

    private static void displayAll() {
        if (courseList.size() == 0) {
            System.out.println("✗ 当前没有数据，请先生成数据！");
            return;
        }
        System.out.println("\n========== 所有课程 ==========");
        courseList.display();
        System.out.println("==============================\n");
    }

    private static void bubbleSortData() {
        if (courseList.size() == 0) {
            System.out.println("✗ 当前没有数据，请先生成数据！");
            return;
        }
        Course[] arr = courseList.toArray();
        SortUtil.bubbleSort(arr, arr.length);
        courseList.fromArray(arr);
        System.out.println("✓ 冒泡排序完成！");
    }

    private static void shellSortData() {
        if (courseList.size() == 0) {
            System.out.println("✗ 当前没有数据，请先生成数据！");
            return;
        }
        Course[] arr = courseList.toArray();
        SortUtil.shellSort(arr, arr.length);
        courseList.fromArray(arr);
        System.out.println("✓ 希尔排序完成！");
    }

    private static void fibonacciSearchData() {
        if (courseList.size() == 0) {
            System.out.println("✗ 当前没有数据，请先生成数据！");
            return;
        }

        System.out.print("请输入要查找的课程ID: ");
        int targetId = scanner.nextInt();
        scanner.nextLine();

        Course[] arr = courseList.toArray();
        int result = SearchUtil.fibonacciSearch(arr, arr.length, targetId);

        if (result != -1) {
            System.out.println("查找成功案例演示完成！");
        } else {
            System.out.println("查找失败案例演示完成！");
        }
    }

    private static void showDesign() {
        System.out.println("\n========== 大学课程管理系统设计思路 ==========");
        System.out.println("\n【1. 实体类设计】");
        System.out.println("  Course类包含6个属性：");
        System.out.println("  - courseId: 课程ID（主关键字，10000-99999随机生成）");
        System.out.println("  - courseName: 课程名称");
        System.out.println("  - instructor: 授课教师");
        System.out.println("  - credits: 学分");
        System.out.println("  - capacity: 容量(人数)");
        System.out.println("  - semester: 学期");

        System.out.println("\n【2. 数据结构】");
        System.out.println("  采用顺序表存储课程对象");
        System.out.println("  - 优点：支持随机访问，查找效率高");
        System.out.println("  - 实现：SeqList类，使用数组存储");

        System.out.println("\n【3. 排序算法】");
        System.out.println("  (1) 冒泡排序：");
        System.out.println("      - 比较相邻元素，逐步将最大值移到末尾");
        System.out.println("      - 优化：如果某趟没有交换，提前结束");
        System.out.println("      - 时间复杂度：O(n²)");
        System.out.println("      - 空间复杂度：O(1)");
        System.out.println("\n  (2) 希尔排序：");
        System.out.println("      - 改进的插入排序，使用增量序列");
        System.out.println("      - 先进行粗调，再进行细调");
        System.out.println("      - 时间复杂度：O(n^1.3) ~ O(n²)");
        System.out.println("      - 空间复杂度：O(1)");

        System.out.println("\n【4. 查找算法】");
        System.out.println("  斐波那契查找：");
        System.out.println("  - 前提：数组必须已排序");
        System.out.println("  - 利用斐波那契数列的黄金分割特性");
        System.out.println("  - 比二分查找更优（减少比较次数）");
        System.out.println("  - 时间复杂度：O(log n)");
        System.out.println("  - 包含成功和失败两种情况的演示");

        System.out.println("\n【5. 系统特点】");
        System.out.println("  ✓ 随机生成10个课程数据");
        System.out.println("  ✓ 详细显示每趟排序结果");
        System.out.println("  ✓ 详细显示每次查找比较过程");
        System.out.println("  ✓ 交互式菜单操作");
        System.out.println("==============================================\n");
    }
}
