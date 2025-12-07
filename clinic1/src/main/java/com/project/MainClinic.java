package com.project;

import java.util.Scanner;

public class MainClinic {
    private static LinkedList appointmentList = new LinkedList();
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
                    insertionSortData();
                    break;
                case 4:
                    quickSortData();
                    break;
                case 5:
                    interpolationSearchData();
                    break;
                case 6:
                    showDesign();
                    break;
                case 0:
                    System.out.println("感谢使用诊所预约管理系统！");
                    System.exit(0);
                default:
                    System.out.println("无效选择，请重新输入！");
            }
        }
    }

    private static void showMenu() {
        System.out.println("\n=============== 主菜单 ===============");
        System.out.println("1. 随机生成预约数据");
        System.out.println("2. 显示所有预约");
        System.out.println("3. 直接插入排序");
        System.out.println("4. 快速排序");
        System.out.println("5. 插值查找（需先排序）");
        System.out.println("6. 查看设计思路");
        System.out.println("0. 退出系统");
        System.out.println("=====================================");
        System.out.print("请选择操作: ");
    }

    private static void generateData() {
        appointmentList.clear();
        for (int i = 0; i < 10; i++) {
            appointmentList.add(Appointment.random());
        }
        System.out.println("✓ 已生成10个随机预约数据！");
    }

    private static void displayAll() {
        if (appointmentList.size() == 0) {
            System.out.println("✗ 当前没有数据，请先生成数据！");
            return;
        }
        System.out.println("\n========== 所有预约 ==========");
        appointmentList.display();
        System.out.println("==============================\n");
    }

    private static void insertionSortData() {
        if (appointmentList.size() == 0) {
            System.out.println("✗ 当前没有数据，请先生成数据！");
            return;
        }
        Appointment[] arr = appointmentList.toArray();
        SortUtil.insertionSort(arr, arr.length);
        appointmentList.fromArray(arr);
        System.out.println("✓ 直接插入排序完成！");
    }

    private static void quickSortData() {
        if (appointmentList.size() == 0) {
            System.out.println("✗ 当前没有数据，请先生成数据！");
            return;
        }
        Appointment[] arr = appointmentList.toArray();
        SortUtil.quickSort(arr, 0, arr.length - 1, true);
        appointmentList.fromArray(arr);
        System.out.println("✓ 快速排序完成！");
    }

    private static void interpolationSearchData() {
        if (appointmentList.size() == 0) {
            System.out.println("✗ 当前没有数据，请先生成数据！");
            return;
        }

        System.out.print("请输入要查找的预约ID: ");
        int targetId = scanner.nextInt();
        scanner.nextLine();

        Appointment[] arr = appointmentList.toArray();
        int result = SearchUtil.interpolationSearch(arr, arr.length, targetId);

        if (result != -1) {
            System.out.println("查找成功案例演示完成！");
        } else {
            System.out.println("查找失败案例演示完成！");
        }
    }

    private static void showDesign() {
        System.out.println("\n========== 诊所预约管理系统设计思路 ==========");
        System.out.println("\n【1. 实体类设计】");
        System.out.println("  Appointment类包含6个属性：");
        System.out.println("  - appointmentId: 预约ID（主关键字，10000-99999随机生成）");
        System.out.println("  - patientName: 患者姓名");
        System.out.println("  - doctorName: 医生姓名");
        System.out.println("  - department: 科室");
        System.out.println("  - fee: 费用");
        System.out.println("  - appointmentDate: 预约日期");

        System.out.println("\n【2. 数据结构】");
        System.out.println("  采用单链表存储预约对象");
        System.out.println("  - 优点：动态分配内存，插入删除效率高");
        System.out.println("  - 实现：LinkedList类，包含Node内部类");

        System.out.println("\n【3. 排序算法】");
        System.out.println("  (1) 直接插入排序：");
        System.out.println("      - 将元素逐个插入到已排序序列中");
        System.out.println("      - 适合小规模或基本有序的数据");
        System.out.println("      - 时间复杂度：O(n²)");
        System.out.println("      - 空间复杂度：O(1)");
        System.out.println("\n  (2) 快速排序：");
        System.out.println("      - 分治思想，选择基准元素分区");
        System.out.println("      - 递归处理左右子数组");
        System.out.println("      - 时间复杂度：O(n log n)");
        System.out.println("      - 空间复杂度：O(log n)");

        System.out.println("\n【4. 查找算法】");
        System.out.println("  插值查找：");
        System.out.println("  - 前提：数组必须已排序且分布均匀");
        System.out.println("  - 根据目标值位置比例估算查找位置");
        System.out.println("  - 比二分查找更适合均匀分布数据");
        System.out.println("  - 时间复杂度：O(log log n)");
        System.out.println("  - 包含成功和失败两种情况的演示");

        System.out.println("\n【5. 系统特点】");
        System.out.println("  ✓ 随机生成10个预约数据");
        System.out.println("  ✓ 详细显示每趟排序结果");
        System.out.println("  ✓ 详细显示每次查找比较过程");
        System.out.println("  ✓ 交互式菜单操作");
        System.out.println("==============================================\n");
    }
}
