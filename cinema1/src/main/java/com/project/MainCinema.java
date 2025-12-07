package com.project;

import java.util.Scanner;

/**
 * 电影院管理系统主程序
 */
public class MainCinema {
    private static SeqList cinemaList = new SeqList();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║     电影院管理系统 - Cinema System     ║");
        System.out.println("║        数据结构大作业 IV 项目          ║");
        System.out.println("╚════════════════════════════════════════╝");

        while (true) {
            showMenu();
            int choice = getChoice();

            switch (choice) {
                case 1:
                    generateData();
                    break;
                case 2:
                    displayData();
                    break;
                case 3:
                    sortByMerge();
                    break;
                case 4:
                    sortByBubble();
                    break;
                case 5:
                    searchData();
                    break;
                case 6:
                    showDesign();
                    break;
                case 0:
                    System.out.println("\n感谢使用电影院管理系统！再见！");
                    scanner.close();
                    return;
                default:
                    System.out.println("\n✗ 无效选项，请重新选择！");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n========== 主菜单 ==========");
        System.out.println("1. 随机生成电影院数据");
        System.out.println("2. 显示所有电影院数据");
        System.out.println("3. 归并排序");
        System.out.println("4. 冒泡排序");
        System.out.println("5. 斐波那契查找");
        System.out.println("6. 查看设计思路");
        System.out.println("0. 退出系统");
        System.out.print("请选择操作: ");
    }

    private static int getChoice() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static void generateData() {
        System.out.print("\n请输入要生成的电影院数量 (建议10-20): ");
        try {
            int count = Integer.parseInt(scanner.nextLine().trim());
            if (count < 1) {
                System.out.println("✗ 数量必须大于0！");
                return;
            }

            cinemaList = new SeqList();
            for (int i = 0; i < count; i++) {
                cinemaList.add(Cinema.random());
            }

            System.out.println("\n✓ 成功生成 " + count + " 条电影院数据！");
            cinemaList.display();
        } catch (NumberFormatException e) {
            System.out.println("✗ 输入格式错误！");
        }
    }

    private static void displayData() {
        if (cinemaList.size() == 0) {
            System.out.println("\n✗ 暂无数据，请先生成数据！");
            return;
        }
        cinemaList.display();
    }

    private static void sortByMerge() {
        if (cinemaList.size() == 0) {
            System.out.println("\n✗ 暂无数据，请先生成数据！");
            return;
        }
        SortUtil.mergeSort(cinemaList);
    }

    private static void sortByBubble() {
        if (cinemaList.size() == 0) {
            System.out.println("\n✗ 暂无数据，请先生成数据！");
            return;
        }
        SortUtil.bubbleSort(cinemaList);
    }

    private static void searchData() {
        if (cinemaList.size() == 0) {
            System.out.println("\n✗ 暂无数据，请先生成数据！");
            return;
        }

        System.out.println("\n========== 斐波那契查找演示 ==========");
        
        // 查找成功案例
        int existingId = cinemaList.get(0).getCinemaId();
        System.out.println("\n【案例1：查找成功】");
        SearchUtil.fibonacciSearch(cinemaList, existingId);

        // 查找失败案例
        System.out.println("\n\n【案例2：查找失败】");
        SearchUtil.fibonacciSearch(cinemaList, 99999);
    }

    private static void showDesign() {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║            电影院管理系统 - 设计思路                ║");
        System.out.println("╚════════════════════════════════════════════════════╝");
        System.out.println("\n【1. 实体类设计】");
        System.out.println("  类名: Cinema (电影院)");
        System.out.println("  属性: cinemaId(影院ID), name(名称), location(位置),");
        System.out.println("       halls(影厅数), seats(座位数), openYear(开业年份)");
        System.out.println("  主关键字: cinemaId (范围: 10000-99999)");
        
        System.out.println("\n【2. 数据结构】");
        System.out.println("  类型: 顺序表 (SeqList)");
        System.out.println("  特点: 支持随机访问，动态扩容");
        
        System.out.println("\n【3. 排序算法】");
        System.out.println("  算法1: 归并排序 (Merge Sort)");
        System.out.println("    - 时间复杂度: O(n log n)");
        System.out.println("    - 空间复杂度: O(n)");
        System.out.println("    - 稳定性: 稳定");
        System.out.println("    - 思路: 分治法，递归地将数组分成两半，排序后合并");
        
        System.out.println("\n  算法2: 冒泡排序 (Bubble Sort)");
        System.out.println("    - 时间复杂度: O(n²)");
        System.out.println("    - 空间复杂度: O(1)");
        System.out.println("    - 稳定性: 稳定");
        System.out.println("    - 思路: 相邻元素两两比较，大的后移，每趟确定一个最大值");
        
        System.out.println("\n【4. 查找算法】");
        System.out.println("  算法: 斐波那契查找 (Fibonacci Search)");
        System.out.println("    - 时间复杂度: O(log n)");
        System.out.println("    - 前提条件: 数据必须有序");
        System.out.println("    - 思路: 利用斐波那契数列特性进行分割查找");
        System.out.println("    - 优点: 只需加减运算，不需要除法");
        
        System.out.println("\n【5. 项目特色】");
        System.out.println("  ✓ 完整的交互式菜单");
        System.out.println("  ✓ 详细的排序过程输出");
        System.out.println("  ✓ 详细的查找过程输出");
        System.out.println("  ✓ 包含成功和失败的查找案例");
        System.out.println("  ✓ 随机数据生成功能");
        System.out.println("════════════════════════════════════════════════════\n");
    }
}
