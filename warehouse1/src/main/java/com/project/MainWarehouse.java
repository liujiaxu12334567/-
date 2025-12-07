package com.project;

import java.util.Scanner;

/**
 * 仓库管理系统主程序
 */
public class MainWarehouse {
    private static LinkedList warehouseList = new LinkedList();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║   仓库管理系统 - Warehouse System      ║");
        System.out.println("║        数据结构大作业 IV 项目          ║");
        System.out.println("╚════════════════════════════════════════╝");

        while (true) {
            showMenu();
            int choice = getChoice();

            switch (choice) {
                case 1: generateData(); break;
                case 2: displayData(); break;
                case 3: sortByShell(); break;
                case 4: sortByInsertion(); break;
                case 5: searchData(); break;
                case 6: showDesign(); break;
                case 0:
                    System.out.println("\n感谢使用仓库管理系统！再见！");
                    scanner.close();
                    return;
                default:
                    System.out.println("\n✗ 无效选项，请重新选择！");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n========== 主菜单 ==========");
        System.out.println("1. 随机生成仓库数据");
        System.out.println("2. 显示所有仓库数据");
        System.out.println("3. 希尔排序");
        System.out.println("4. 直接插入排序");
        System.out.println("5. 二分查找");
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
        System.out.print("\n请输入要生成的仓库数量 (建议10-20): ");
        try {
            int count = Integer.parseInt(scanner.nextLine().trim());
            if (count < 1) {
                System.out.println("✗ 数量必须大于0！");
                return;
            }

            warehouseList = new LinkedList();
            for (int i = 0; i < count; i++) {
                warehouseList.add(Warehouse.random());
            }

            System.out.println("\n✓ 成功生成 " + count + " 条仓库数据！");
            warehouseList.display();
        } catch (NumberFormatException e) {
            System.out.println("✗ 输入格式错误！");
        }
    }

    private static void displayData() {
        if (warehouseList.size() == 0) {
            System.out.println("\n✗ 暂无数据，请先生成数据！");
            return;
        }
        warehouseList.display();
    }

    private static void sortByShell() {
        if (warehouseList.size() == 0) {
            System.out.println("\n✗ 暂无数据，请先生成数据！");
            return;
        }
        SortUtil.shellSort(warehouseList);
    }

    private static void sortByInsertion() {
        if (warehouseList.size() == 0) {
            System.out.println("\n✗ 暂无数据，请先生成数据！");
            return;
        }
        SortUtil.insertionSort(warehouseList);
    }

    private static void searchData() {
        if (warehouseList.size() == 0) {
            System.out.println("\n✗ 暂无数据，请先生成数据！");
            return;
        }

        System.out.println("\n========== 二分查找演示 ==========");
        
        int existingId = warehouseList.get(0).getWarehouseId();
        System.out.println("\n【案例1：查找成功】");
        SearchUtil.binarySearch(warehouseList, existingId);

        System.out.println("\n\n【案例2：查找失败】");
        SearchUtil.binarySearch(warehouseList, 99999);
    }

    private static void showDesign() {
        System.out.println("\n╔════════════════════════════════════════════════════╗");
        System.out.println("║            仓库管理系统 - 设计思路                  ║");
        System.out.println("╚════════════════════════════════════════════════════╝");
        System.out.println("\n【1. 实体类设计】");
        System.out.println("  类名: Warehouse (仓库)");
        System.out.println("  属性: warehouseId(仓库ID), name(名称), address(地址),");
        System.out.println("       area(面积), capacity(容量), buildYear(建造年份)");
        System.out.println("  主关键字: warehouseId (范围: 10000-99999)");
        
        System.out.println("\n【2. 数据结构】");
        System.out.println("  类型: 单链表 (LinkedList)");
        System.out.println("  特点: 动态存储，插入删除方便");
        
        System.out.println("\n【3. 排序算法】");
        System.out.println("  算法1: 希尔排序 (Shell Sort)");
        System.out.println("    - 时间复杂度: O(n^1.3)");
        System.out.println("    - 空间复杂度: O(1)");
        System.out.println("    - 稳定性: 不稳定");
        System.out.println("    - 思路: 分组插入排序，逐步缩小增量");
        
        System.out.println("\n  算法2: 直接插入排序 (Insertion Sort)");
        System.out.println("    - 时间复杂度: O(n²)");
        System.out.println("    - 空间复杂度: O(1)");
        System.out.println("    - 稳定性: 稳定");
        System.out.println("    - 思路: 逐个插入到已排序序列的正确位置");
        
        System.out.println("\n【4. 查找算法】");
        System.out.println("  算法: 二分查找 (Binary Search)");
        System.out.println("    - 时间复杂度: O(log n)");
        System.out.println("    - 前提条件: 数据必须有序");
        System.out.println("    - 思路: 每次比较中间元素，缩小一半查找范围");
        
        System.out.println("\n【5. 项目特色】");
        System.out.println("  ✓ 使用单链表数据结构");
        System.out.println("  ✓ 详细的排序过程输出");
        System.out.println("  ✓ 详细的查找过程输出");
        System.out.println("  ✓ 包含成功和失败的查找案例");
        System.out.println("════════════════════════════════════════════════════\n");
    }
}
