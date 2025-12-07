package com.project;

import java.util.Random;
import java.util.Scanner;

public class MainPark {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ParkSeqList list = new ParkSeqList();
        Random rnd = new Random();

        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║   停车场管理系统 - 数据结构大作业      ║");
        System.out.println("║         Parking Management             ║");
        System.out.println("╚════════════════════════════════════════╝");

        while (true) {
            System.out.println("\n=============== 主菜单 ===============");
            System.out.println("1. 随机生成停车位数据");
            System.out.println("2. 显示所有停车位");
            System.out.println("3. 直接选择排序");
            System.out.println("4. 直接插入排序");
            System.out.println("5. 二分查找（需先排序）");
            System.out.println("6. 查看设计思路");
            System.out.println("0. 退出系统");
            System.out.println("=====================================");
            System.out.print("请选择操作: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("请输入要生成的停车位数量 (建议10-20): ");
                    int count = scanner.nextInt();
                    list = new ParkSeqList();
                    for (int i = 0; i < count; i++) {
                        list.add(ParkingSpot.random(rnd));
                    }
                    System.out.println("✓ 成功生成 " + count + " 个停车位数据！");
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
                        ParkingSpot[] arr = new ParkingSpot[list.getLength()];
                        for (int i = 0; i < list.getLength(); i++) {
                            arr[i] = list.get(i);
                        }
                        ParkSortUtils.selectionSort(arr, list.getLength());
                        System.out.println("✓ 排序完成！");
                    }
                    break;

                case 4:
                    if (list.getLength() == 0) {
                        System.out.println("✗ 数据为空，请先生成数据！");
                    } else {
                        ParkingSpot[] arr = new ParkingSpot[list.getLength()];
                        for (int i = 0; i < list.getLength(); i++) {
                            arr[i] = list.get(i);
                        }
                        ParkSortUtils.insertionSort(arr, list.getLength());
                        System.out.println("✓ 排序完成！");
                    }
                    break;

                case 5:
                    if (list.getLength() == 0) {
                        System.out.println("✗ 数据为空，请先生成数据！");
                    } else {
                        ParkingSpot[] arr = new ParkingSpot[list.getLength()];
                        for (int i = 0; i < list.getLength(); i++) {
                            arr[i] = list.get(i);
                        }
                        ParkSortUtils.selectionSort(arr, list.getLength());
                        System.out.print("请输入要查找的停车位ID: ");
                        int targetId = scanner.nextInt();
                        ParkSearchUtils.binarySearch(arr, list.getLength(), targetId);
                    }
                    break;

                case 6:
                    System.out.println("\n【系统设计思路】");
                    System.out.println("实体类: ParkingSpot (spotId, floor, section, carNumber, fee, hours)");
                    System.out.println("数据结构: 顺序表");
                    System.out.println("排序算法: 直接选择排序、直接插入排序");
                    System.out.println("查找算法: 二分查找\n");
                    break;

                case 0:
                    System.out.println("\n感谢使用停车场管理系统！再见！");
                    scanner.close();
                    return;

                default:
                    System.out.println("✗ 无效选择，请重新输入！");
            }
        }
    }
}
