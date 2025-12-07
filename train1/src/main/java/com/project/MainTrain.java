package com.project;

import java.util.Random;
import java.util.Scanner;

public class MainTrain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TrainLinkedList list = new TrainLinkedList();
        Random rnd = new Random();

        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║   火车票管理系统 - 数据结构大作业      ║");
        System.out.println("║        Train Ticket Management         ║");
        System.out.println("╚════════════════════════════════════════╝");

        while (true) {
            System.out.println("\n=============== 主菜单 ===============");
            System.out.println("1. 随机生成火车票数据");
            System.out.println("2. 显示所有火车票");
            System.out.println("3. 希尔排序");
            System.out.println("4. 直接选择排序");
            System.out.println("5. 插值查找（需先排序）");
            System.out.println("6. 查看设计思路");
            System.out.println("0. 退出系统");
            System.out.println("=====================================");
            System.out.print("请选择操作: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("请输入要生成的火车票数量 (建议10-20): ");
                    int count = scanner.nextInt();
                    list = new TrainLinkedList();
                    for (int i = 0; i < count; i++) {
                        list.add(TrainTicket.random(rnd));
                    }
                    System.out.println("✓ 成功生成 " + count + " 个火车票数据！");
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
                        TrainTicket[] arr = list.toArray();
                        TrainSortUtils.shellSort(arr, arr.length);
                        System.out.println("✓ 排序完成！");
                    }
                    break;

                case 4:
                    if (list.getLength() == 0) {
                        System.out.println("✗ 数据为空，请先生成数据！");
                    } else {
                        TrainTicket[] arr = list.toArray();
                        TrainSortUtils.selectionSort(arr, arr.length);
                        System.out.println("✓ 排序完成！");
                    }
                    break;

                case 5:
                    if (list.getLength() == 0) {
                        System.out.println("✗ 数据为空，请先生成数据！");
                    } else {
                        TrainTicket[] arr = list.toArray();
                        TrainSortUtils.shellSort(arr, arr.length);
                        System.out.print("请输入要查找的火车票ID: ");
                        int targetId = scanner.nextInt();
                        TrainSearchUtils.interpolationSearch(arr, arr.length, targetId);
                    }
                    break;

                case 6:
                    System.out.println("\n【系统设计思路】");
                    System.out.println("实体类: TrainTicket (ticketId, trainNumber, departure, destination, price, seatNumber)");
                    System.out.println("数据结构: 单链表");
                    System.out.println("排序算法: 希尔排序、直接选择排序");
                    System.out.println("查找算法: 插值查找\n");
                    break;

                case 0:
                    System.out.println("\n感谢使用火车票管理系统！再见！");
                    scanner.close();
                    return;

                default:
                    System.out.println("✗ 无效选择，请重新输入！");
            }
        }
    }
}
