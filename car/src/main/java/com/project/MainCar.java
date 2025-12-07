package com.project;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;
import java.util.Scanner;

public class MainCar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rnd = new Random();

        CarSeqList list = new CarSeqList();
        boolean running = true;
        Car[] working = null;

        while (running) {
            System.out.println();
            System.out.println("==== 汽车管理（数据结构IV大作业）====");
            System.out.println("1. 随机生成汽车数据(>=10)");
            System.out.println("2. 显示当前列表");
            System.out.println("3. 归并排序(按车辆ID升序，打印每趟)");
            System.out.println("4. 直接选择排序(按车辆ID升序，打印每趟)");
            System.out.println("5. 插值查找(按车辆ID，打印比较过程)");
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
                    for (int i = 0; i < n; i++) list.add(Car.random(rnd));
                    working = list.toArray();
                    System.out.println("已生成 " + n + " 条数据。");
                    break;
                }
                case "2": {
                    if (list.isEmpty()) { System.out.println("列表为空，请先生成数据。"); break; }
                    for (Car car : list.toArray()) System.out.println(car);
                    break;
                }
                case "3": {
                    if (list.isEmpty()) { System.out.println("列表为空，请先生成数据。"); break; }
                    working = list.toArray();
                    CarSortUtils.mergeSort(working, Comparator.comparingInt(Car::getCarId));
                    System.out.println("排序后(按车辆ID):");
                    for (Car car : working) System.out.println(car);
                    break;
                }
                case "4": {
                    if (list.isEmpty()) { System.out.println("列表为空，请先生成数据。"); break; }
                    working = list.toArray();
                    CarSortUtils.selectionSort(working, Comparator.comparingInt(Car::getCarId));
                    System.out.println("排序后(按车辆ID):");
                    for (Car car : working) System.out.println(car);
                    break;
                }
                case "5": {
                    if (list.isEmpty()) { System.out.println("列表为空，请先生成数据。"); break; }
                    // 查找前强制预排序
                    working = list.toArray();
                    CarSortUtils.mergeSort(working, Comparator.comparingInt(Car::getCarId));
                    System.out.print("查找前的关键字序列: ");
                    System.out.println(Arrays.toString(
                            Arrays.stream(working).mapToInt(Car::getCarId).toArray()
                    ));
                    System.out.print("请输入要查找的车辆ID: ");
                    String s = sc.nextLine().trim();
                    int key;
                    try { key = Integer.parseInt(s); } catch (Exception e) { System.out.println("输入非法。"); break; }
                    int idx = CarSearchUtils.interpolationSearchById(working, key);
                    if (idx >= 0) System.out.println("找到: " + working[idx]);
                    else System.out.println("未找到车辆ID=" + key);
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
        System.out.println("归并排序：递归地将数组分成两半，分别排序后合并；采用分治策略，每次合并时输出当前车辆ID序列。");
        System.out.println("直接选择排序：每趟从未排序序列中选择最小的元素，放到已排序序列的末尾；每趟输出当前车辆ID序列。");
        System.out.println("—— 查找设计思路 ——");
        System.out.println("插值查找：类似二分查找，但使用插值公式计算中间位置pos=left+(key-arr[left])/(arr[right]-arr[left])*(right-left)，适合数据分布均匀的有序数组；打印每次比较的对象与方向。");
    }
}
