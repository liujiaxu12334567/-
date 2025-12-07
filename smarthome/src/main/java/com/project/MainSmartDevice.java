package com.project;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;
import java.util.Scanner;

public class MainSmartDevice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rnd = new Random();

        SmartDeviceSeqList list = new SmartDeviceSeqList(16);
        boolean running = true;
        SmartDevice[] working = null;

        while (running) {
            System.out.println();
            System.out.println("==== 智能家居设备管理系统（数据结构IV大作业）====");
            System.out.println("1. 随机生成设备数据(>=10)");
            System.out.println("2. 显示当前列表");
            System.out.println("3. 快速排序(按设备ID升序，打印每趟)");
            System.out.println("4. 堆排序(按设备ID升序，打印每趟)");
            System.out.println("5. 斐波那契查找(按设备ID，打印比较过程)");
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
                    for (int i = 0; i < n; i++) list.add(SmartDevice.random(rnd));
                    working = list.toArray();
                    System.out.println("已生成 " + n + " 条数据。");
                    break;
                }
                case "2": {
                    if (list.isEmpty()) { System.out.println("列表为空，请先生成数据。"); break; }
                    for (SmartDevice device : list.toArray()) System.out.println(device);
                    break;
                }
                case "3": {
                    if (list.isEmpty()) { System.out.println("列表为空，请先生成数据。"); break; }
                    working = list.toArray();
                    SmartDeviceSortUtils.quickSort(working, Comparator.comparingInt(SmartDevice::getDeviceId));
                    System.out.println("排序后(按设备ID):");
                    for (SmartDevice device : working) System.out.println(device);
                    break;
                }
                case "4": {
                    if (list.isEmpty()) { System.out.println("列表为空，请先生成数据。"); break; }
                    working = list.toArray();
                    SmartDeviceSortUtils.heapSort(working, Comparator.comparingInt(SmartDevice::getDeviceId));
                    System.out.println("排序后(按设备ID):");
                    for (SmartDevice device : working) System.out.println(device);
                    break;
                }
                case "5": {
                    if (list.isEmpty()) { System.out.println("列表为空，请先生成数据。"); break; }
                    // 查找前强制预排序
                    working = list.toArray();
                    SmartDeviceSortUtils.heapSort(working, Comparator.comparingInt(SmartDevice::getDeviceId));
                    System.out.print("查找前的关键字序列: ");
                    System.out.println(Arrays.toString(
                            Arrays.stream(working).mapToInt(SmartDevice::getDeviceId).toArray()
                    ));
                    System.out.print("请输入要查找的设备ID: ");
                    String s = sc.nextLine().trim();
                    int key;
                    try { key = Integer.parseInt(s); } catch (Exception e) { System.out.println("输入非法。"); break; }
                    int idx = SmartDeviceSearchUtils.fibonacciSearchByDeviceId(working, key);
                    if (idx >= 0) System.out.println("找到: " + working[idx]);
                    else System.out.println("未找到deviceId=" + key);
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
        System.out.println("快速排序：选择一个基准元素，通过一趟排序将数组分成两部分，递归对两部分进行排序，每趟排序后输出当前设备ID序列。");
        System.out.println("堆排序：先建立大顶堆，然后将堆顶元素与末尾元素交换，调整剩余元素为大顶堆，重复此过程，每趟输出当前设备ID序列。");
        System.out.println("—— 查找设计思路 ——");
        System.out.println("斐波那契查找：基于黄金分割原理，使用斐波那契数列确定中间位置，适合均匀分布的数据，打印每次比较的对象与方向。");
    }
}