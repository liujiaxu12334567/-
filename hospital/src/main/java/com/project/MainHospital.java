package com.project;

import java.util.Random;
import java.util.Scanner;

public class MainHospital {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HospitalSeqList list = new HospitalSeqList();
        Random rnd = new Random();

        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║    医院管理系统 - 数据结构大作业       ║");
        System.out.println("║         Hospital Management            ║");
        System.out.println("╚════════════════════════════════════════╝");

        while (true) {
            System.out.println("\n=============== 主菜单 ===============");
            System.out.println("1. 随机生成医院数据");
            System.out.println("2. 显示所有医院");
            System.out.println("3. 冒泡排序");
            System.out.println("4. 直接插入排序");
            System.out.println("5. 二分查找（需先排序）");
            System.out.println("6. 查看设计思路");
            System.out.println("0. 退出系统");
            System.out.println("=====================================");
            System.out.print("请选择操作: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("请输入要生成的医院数量 (建议10-20): ");
                    int count = scanner.nextInt();
                    list = new HospitalSeqList();
                    for (int i = 0; i < count; i++) {
                        list.add(Hospital.random(rnd));
                    }
                    System.out.println("✓ 成功生成 " + count + " 个医院数据！");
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
                        Hospital[] arr = new Hospital[list.getLength()];
                        for (int i = 0; i < list.getLength(); i++) {
                            arr[i] = list.get(i);
                        }
                        HospitalSortUtils.bubbleSort(arr, list.getLength());
                        System.out.println("✓ 排序完成！");
                    }
                    break;

                case 4:
                    if (list.getLength() == 0) {
                        System.out.println("✗ 数据为空，请先生成数据！");
                    } else {
                        Hospital[] arr = new Hospital[list.getLength()];
                        for (int i = 0; i < list.getLength(); i++) {
                            arr[i] = list.get(i);
                        }
                        HospitalSortUtils.insertionSort(arr, list.getLength());
                        System.out.println("✓ 排序完成！");
                    }
                    break;

                case 5:
                    if (list.getLength() == 0) {
                        System.out.println("✗ 数据为空，请先生成数据！");
                    } else {
                        // 先排序
                        Hospital[] arr = new Hospital[list.getLength()];
                        for (int i = 0; i < list.getLength(); i++) {
                            arr[i] = list.get(i);
                        }
                        HospitalSortUtils.insertionSort(arr, list.getLength());

                        System.out.print("请输入要查找的医院ID: ");
                        int targetId = scanner.nextInt();
                        HospitalSearchUtils.binarySearch(arr, list.getLength(), targetId);
                    }
                    break;

                case 6:
                    printDesignIdea();
                    break;

                case 0:
                    System.out.println("\n感谢使用医院管理系统！再见！");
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
        System.out.println("  类名: Hospital");
        System.out.println("  属性: hospitalId(医院ID-主关键字), name(名称)");
        System.out.println("        location(位置), beds(床位数)");
        System.out.println("        rating(评分), foundYear(成立年份)");
        System.out.println("  主关键字: hospitalId (1000-9999)");
        
        System.out.println("\n【2. 数据结构】");
        System.out.println("  结构: 顺序表 (HospitalSeqList)");
        System.out.println("  优点: 支持随机访问，查找效率高");
        
        System.out.println("\n【3. 排序算法】");
        System.out.println("  算法1: 冒泡排序");
        System.out.println("    - 时间复杂度: O(n²)");
        System.out.println("    - 空间复杂度: O(1)");
        System.out.println("    - 稳定性: 稳定");
        System.out.println("  算法2: 直接插入排序");
        System.out.println("    - 时间复杂度: O(n²)");
        System.out.println("    - 空间复杂度: O(1)");
        System.out.println("    - 稳定性: 稳定");
        
        System.out.println("\n【4. 查找算法】");
        System.out.println("  算法: 二分查找");
        System.out.println("    - 前提条件: 数组必须有序");
        System.out.println("    - 时间复杂度: O(log n)");
        System.out.println("    - 空间复杂度: O(1)");
        System.out.println("    - 适用场景: 有序数组的快速查找");
        System.out.println("\n══════════════════════════════════════════════════\n");
    }
}
