package com.project;

import java.util.Scanner;

public class MainSupermarket {
    private static LinkedList productList = new LinkedList();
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
                    heapSortData();
                    break;
                case 4:
                    mergeSortData();
                    break;
                case 5:
                    binarySearchData();
                    break;
                case 6:
                    showDesign();
                    break;
                case 0:
                    System.out.println("感谢使用超市商品管理系统！");
                    System.exit(0);
                default:
                    System.out.println("无效选择，请重新输入！");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n=============== 主菜单 ===============");
        System.out.println("1. 随机生成商品数据");
        System.out.println("2. 显示所有商品");
        System.out.println("3. 堆排序");
        System.out.println("4. 归并排序");
        System.out.println("5. 二分查找（需先排序）");
        System.out.println("6. 查看设计思路");
        System.out.println("0. 退出系统");
        System.out.println("=====================================");
        System.out.print("请选择操作: ");
    }

    private static void generateData() {
        productList = new LinkedList();
        for (int i = 0; i < 10; i++) {
            productList.add(Product.random());
        }
        System.out.println("✓ 已生成10个随机商品数据！");
    }

    private static void displayAll() {
        if (productList.size() == 0) {
            System.out.println("✗ 当前没有数据，请先生成数据！");
            return;
        }
        System.out.println("\n========== 所有商品 ==========");
        productList.display();
        System.out.println("==============================\n");
    }

    private static void heapSortData() {
        if (productList.size() == 0) {
            System.out.println("✗ 当前没有数据，请先生成数据！");
            return;
        }
        Product[] arr = productList.toArray();
        SortUtil.heapSort(arr, arr.length);
        productList.fromArray(arr);
        System.out.println("✓ 堆排序完成！");
    }

    private static void mergeSortData() {
        if (productList.size() == 0) {
            System.out.println("✗ 当前没有数据，请先生成数据！");
            return;
        }
        Product[] arr = productList.toArray();
        SortUtil.mergeSort(arr, 0, arr.length - 1, true);
        productList.fromArray(arr);
        System.out.println("✓ 归并排序完成！");
    }

    private static void binarySearchData() {
        if (productList.size() == 0) {
            System.out.println("✗ 当前没有数据，请先生成数据！");
            return;
        }

        System.out.print("请输入要查找的商品ID: ");
        int targetId = scanner.nextInt();
        scanner.nextLine();

        Product[] arr = productList.toArray();
        int result = SearchUtil.binarySearch(arr, arr.length, targetId);

        if (result != -1) {
            System.out.println("查找成功案例演示完成！");
        } else {
            System.out.println("查找失败案例演示完成！");
        }
    }

    private static void showDesign() {
        System.out.println("\n========== 超市商品管理系统设计思路 ==========");
        System.out.println("\n【1. 实体类设计】");
        System.out.println("  Product类包含6个属性：");
        System.out.println("  - productId: 商品ID（主关键字，10000-99999随机生成）");
        System.out.println("  - name: 商品名称");
        System.out.println("  - category: 类别");
        System.out.println("  - price: 价格");
        System.out.println("  - stock: 库存");
        System.out.println("  - shelfLife: 保质期(天)");

        System.out.println("\n【2. 数据结构】");
        System.out.println("  采用单链表存储商品对象");
        System.out.println("  - 优点：动态分配内存，插入删除效率高");
        System.out.println("  - 实现：LinkedList类，包含Node内部类");

        System.out.println("\n【3. 排序算法】");
        System.out.println("  (1) 堆排序：");
        System.out.println("      - 构建最大堆");
        System.out.println("      - 依次取出堆顶元素");
        System.out.println("      - 时间复杂度：O(n log n)");
        System.out.println("      - 空间复杂度：O(1)");
        System.out.println("\n  (2) 归并排序：");
        System.out.println("      - 分治思想，递归分解");
        System.out.println("      - 合并已排序子数组");
        System.out.println("      - 时间复杂度：O(n log n)");
        System.out.println("      - 空间复杂度：O(n)");

        System.out.println("\n【4. 查找算法】");
        System.out.println("  二分查找：");
        System.out.println("  - 前提：数组必须已排序");
        System.out.println("  - 每次比较中间元素，缩小一半范围");
        System.out.println("  - 时间复杂度：O(log n)");
        System.out.println("  - 包含成功和失败两种情况的演示");

        System.out.println("\n【5. 系统特点】");
        System.out.println("  ✓ 随机生成10个商品数据");
        System.out.println("  ✓ 详细显示每趟排序结果");
        System.out.println("  ✓ 详细显示每次查找比较过程");
        System.out.println("  ✓ 交互式菜单操作");
        System.out.println("==============================================\n");
    }
}
