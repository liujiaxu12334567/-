package com.project;

import java.util.Scanner;

public class MainGym {
    private static SeqList gymList = new SeqList();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║    健身房管理系统 - Gym System         ║");
        System.out.println("║        数据结构大作业 IV 项目          ║");
        System.out.println("╚════════════════════════════════════════╝");

        while (true) {
            showMenu();
            int choice = getChoice();

            switch (choice) {
                case 1: generateData(); break;
                case 2: displayData(); break;
                case 3: sortByQuick(); break;
                case 4: sortBySelection(); break;
                case 5: searchData(); break;
                case 6: showDesign(); break;
                case 0:
                    System.out.println("\n感谢使用健身房管理系统！再见！");
                    scanner.close();
                    return;
                default:
                    System.out.println("\n✗ 无效选项，请重新选择！");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n========== 主菜单 ==========");
        System.out.println("1. 随机生成会员数据");
        System.out.println("2. 显示所有会员数据");
        System.out.println("3. 快速排序");
        System.out.println("4. 直接选择排序");
        System.out.println("5. 插值查找");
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
        System.out.print("\n请输入要生成的会员数量 (建议10-20): ");
        try {
            int count = Integer.parseInt(scanner.nextLine().trim());
            if (count < 1) {
                System.out.println("✗ 数量必须大于0！");
                return;
            }

            gymList = new SeqList();
            for (int i = 0; i < count; i++) {
                gymList.add(GymMember.random());
            }

            System.out.println("\n✓ 成功生成 " + count + " 条会员数据！");
            gymList.display();
        } catch (NumberFormatException e) {
            System.out.println("✗ 输入格式错误！");
        }
    }

    private static void displayData() {
        if (gymList.size() == 0) {
            System.out.println("\n✗ 暂无数据，请先生成数据！");
            return;
        }
        gymList.display();
    }

    private static void sortByQuick() {
        if (gymList.size() == 0) {
            System.out.println("\n✗ 暂无数据，请先生成数据！");
            return;
        }
        SortUtil.quickSort(gymList);
    }

    private static void sortBySelection() {
        if (gymList.size() == 0) {
            System.out.println("\n✗ 暂无数据，请先生成数据！");
            return;
        }
        SortUtil.selectionSort(gymList);
    }

    private static void searchData() {
        if (gymList.size() == 0) {
            System.out.println("\n✗ 暂无数据，请先生成数据！");
            return;
        }

        System.out.println("\n========== 插值查找演示 ==========");
        
        int existingId = gymList.get(0).getMemberId();
        System.out.println("\n【案例1：查找成功】");
        SearchUtil.interpolationSearch(gymList, existingId);

        System.out.println("\n\n【案例2：查找失败】");
        SearchUtil.interpolationSearch(gymList, 99999);
    }

    private static void showDesign() {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║          健身房管理系统 - 设计思路                  ║");
        System.out.println("╚════════════════════════════════════════════════════╝");
        System.out.println("\n【1. 实体类设计】");
        System.out.println("  类名: GymMember (健身房会员)");
        System.out.println("  属性: memberId(会员ID), name(姓名), membershipType(会员类型),");
        System.out.println("       age(年龄), weight(体重), joinYear(加入年份)");
        System.out.println("  主关键字: memberId (范围: 10000-99999)");
        
        System.out.println("\n【2. 数据结构】");
        System.out.println("  类型: 顺序表 (SeqList)");
        System.out.println("  特点: 支持随机访问，动态扩容");
        
        System.out.println("\n【3. 排序算法】");
        System.out.println("  算法1: 快速排序 (Quick Sort)");
        System.out.println("    - 时间复杂度: O(n log n)");
        System.out.println("    - 空间复杂度: O(log n)");
        System.out.println("    - 稳定性: 不稳定");
        System.out.println("    - 思路: 选择基准元素，分区后递归排序");
        
        System.out.println("\n  算法2: 直接选择排序 (Selection Sort)");
        System.out.println("    - 时间复杂度: O(n²)");
        System.out.println("    - 空间复杂度: O(1)");
        System.out.println("    - 稳定性: 不稳定");
        System.out.println("    - 思路: 每趟选择最小元素放到前面");
        
        System.out.println("\n【4. 查找算法】");
        System.out.println("  算法: 插值查找 (Interpolation Search)");
        System.out.println("    - 时间复杂度: O(log log n)");
        System.out.println("    - 前提条件: 数据必须有序且分布均匀");
        System.out.println("    - 思路: 根据值的分布估算位置进行查找");
        
        System.out.println("\n【5. 项目特色】");
        System.out.println("  ✓ 完整的交互式菜单");
        System.out.println("  ✓ 详细的排序过程输出");
        System.out.println("  ✓ 详细的查找过程输出");
        System.out.println("  ✓ 包含成功和失败的查找案例");
        System.out.println("════════════════════════════════════════════════════\n");
    }
}
