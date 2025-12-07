package com.project;

import java.util.Random;
import java.util.Scanner;

public class MainBank {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BankSeqList list = new BankSeqList();
        Random rnd = new Random();

        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║   银行账户管理系统 - 数据结构大作业    ║");
        System.out.println("║         Bank Account Management        ║");
        System.out.println("╚════════════════════════════════════════╝");

        while (true) {
            System.out.println("\n=============== 主菜单 ===============");
            System.out.println("1. 随机生成账户数据");
            System.out.println("2. 显示所有账户");
            System.out.println("3. 冒泡排序");
            System.out.println("4. 希尔排序");
            System.out.println("5. 二分查找（需先排序）");
            System.out.println("6. 查看设计思路");
            System.out.println("0. 退出系统");
            System.out.println("=====================================");
            System.out.print("请选择操作: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("请输入要生成的账户数量 (建议10-20): ");
                    int count = scanner.nextInt();
                    list = new BankSeqList();
                    for (int i = 0; i < count; i++) {
                        list.add(BankAccount.random(rnd));
                    }
                    System.out.println("✓ 成功生成 " + count + " 个账户数据！");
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
                        BankAccount[] arr = new BankAccount[list.getLength()];
                        for (int i = 0; i < list.getLength(); i++) {
                            arr[i] = list.get(i);
                        }
                        BankSortUtils.bubbleSort(arr, list.getLength());
                        System.out.println("✓ 排序完成！");
                    }
                    break;

                case 4:
                    if (list.getLength() == 0) {
                        System.out.println("✗ 数据为空，请先生成数据！");
                    } else {
                        BankAccount[] arr = new BankAccount[list.getLength()];
                        for (int i = 0; i < list.getLength(); i++) {
                            arr[i] = list.get(i);
                        }
                        BankSortUtils.shellSort(arr, list.getLength());
                        System.out.println("✓ 排序完成！");
                    }
                    break;

                case 5:
                    if (list.getLength() == 0) {
                        System.out.println("✗ 数据为空，请先生成数据！");
                    } else {
                        BankAccount[] arr = new BankAccount[list.getLength()];
                        for (int i = 0; i < list.getLength(); i++) {
                            arr[i] = list.get(i);
                        }
                        BankSortUtils.shellSort(arr, list.getLength());
                        System.out.print("请输入要查找的账户ID: ");
                        int targetId = scanner.nextInt();
                        BankSearchUtils.binarySearch(arr, list.getLength(), targetId);
                    }
                    break;

                case 6:
                    System.out.println("\n【系统设计思路】");
                    System.out.println("实体类: BankAccount (accountId, accountNumber, ownerName, accountType, balance, openYear)");
                    System.out.println("数据结构: 顺序表");
                    System.out.println("排序算法: 冒泡排序、希尔排序");
                    System.out.println("查找算法: 二分查找\n");
                    break;

                case 0:
                    System.out.println("\n感谢使用银行账户管理系统！再见！");
                    scanner.close();
                    return;

                default:
                    System.out.println("✗ 无效选择，请重新输入！");
            }
        }
    }
}
