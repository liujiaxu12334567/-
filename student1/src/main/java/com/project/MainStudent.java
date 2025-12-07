package com.project;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;
import java.util.Scanner;

public class MainStudent {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rnd = new Random();

        StudentLinkedList list = new StudentLinkedList();
        boolean running = true;
        Student[] working = null;

        while (running) {
            System.out.println();
            System.out.println("==== 学生管理（数据结构IV大作业）====");
            System.out.println("1. 随机生成学生数据(>=10)");
            System.out.println("2. 显示当前列表");
            System.out.println("3. 希尔排序(按学号升序，打印每趟)");
            System.out.println("4. 归并排序(按学号升序，打印每趟)");
            System.out.println("5. 插值查找(按学号，打印比较过程)");
            System.out.println("6. 打印设计思路");
            System.out.println("0. 退出");
            System.out.print("请选择: ");
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1": {
                    list.clear();
                    int n = 10;
                    System.out.print("请输入要生成的数量(>=10，默认10): ");
                    String s = sc.nextLine().trim();
                    try { if (!s.isEmpty()) n = Math.max(10, Integer.parseInt(s)); } catch (Exception ignored) {}
                    for (int i = 0; i < n; i++) list.add(Student.random(rnd));
                    working = list.toArray();
                    System.out.println("已生成 " + n + " 条数据。");
                    break;
                }
                case "2": {
                    if (list.isEmpty()) { System.out.println("列表为空，请先生成数据。"); break; }
                    for (Student stu : list.toArray()) System.out.println(stu);
                    break;
                }
                case "3": {
                    if (list.isEmpty()) { System.out.println("列表为空，请先生成数据。"); break; }
                    working = list.toArray();
                    StudentSortUtils.shellSort(working, Comparator.comparingInt(Student::getStudentId));
                    list.fromArray(working);
                    System.out.println("排序后(按学号):");
                    for (Student stu : working) System.out.println(stu);
                    break;
                }
                case "4": {
                    if (list.isEmpty()) { System.out.println("列表为空，请先生成数据。"); break; }
                    working = list.toArray();
                    StudentSortUtils.mergeSort(working, Comparator.comparingInt(Student::getStudentId));
                    list.fromArray(working);
                    System.out.println("排序后(按学号):");
                    for (Student stu : working) System.out.println(stu);
                    break;
                }
                case "5": {
                    if (list.isEmpty()) { System.out.println("列表为空，请先生成数据。"); break; }
                    // 查找前强制预排序
                    working = list.toArray();
                    StudentSortUtils.shellSort(working, Comparator.comparingInt(Student::getStudentId));
                    list.fromArray(working);
                    System.out.print("查找前的关键字序列: ");
                    System.out.println(Arrays.toString(
                            Arrays.stream(working).mapToInt(Student::getStudentId).toArray()
                    ));
                    System.out.print("请输入要查找的学号: ");
                    String s = sc.nextLine().trim();
                    int key;
                    try { key = Integer.parseInt(s); } catch (Exception e) { System.out.println("输入非法。"); break; }
                    int idx = StudentSearchUtils.interpolationSearchById(working, key);
                    if (idx >= 0) System.out.println("找到: " + working[idx]);
                    else System.out.println("未找到学号=" + key);
                    break;
                }
                case "6": {
                    printDesignNotes();
                    break;
                }
                case "0": running = false; break;
                default: System.out.println("无效选择。");
            }
        }
        sc.close();
    }

    private static void printDesignNotes() {
        System.out.println("—— 排序设计思路 ——");
        System.out.println("希尔排序：按不同间隔(gap)对元素进行分组，对每组进行插入排序，逐步缩小gap直到为1；每趟输出当前学号序列及gap值。");
        System.out.println("归并排序：递归地将数组分成两半，分别排序后合并；采用分治策略，每次合并时输出当前学号序列。");
        System.out.println("—— 查找设计思路 ——");
        System.out.println("插值查找：类似二分查找，但使用插值公式计算中间位置pos=left+(key-arr[left])/(arr[right]-arr[left])*(right-left)，适合数据分布均匀的有序数组；打印每次比较的对象与方向。");
    }
}
