package com.project;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;
import java.util.Scanner;

public class MainTouristSpot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rnd = new Random();

        TouristSpotSeqList list = new TouristSpotSeqList(16);
        boolean running = true;
        TouristSpot[] working = null;

        while (running) {
            System.out.println();
            System.out.println("==== 旅游景点管理系统（数据结构IV大作业）====");
            System.out.println("1. 随机生成景点数据(>=10)");
            System.out.println("2. 显示当前列表");
            System.out.println("3. 快速排序(按景点ID升序，打印每趟)");
            System.out.println("4. 归并排序(按景点ID升序，打印每趟)");
            System.out.println("5. 斐波那契查找(按景点ID，打印比较过程)");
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
                    for (int i = 0; i < n; i++) list.add(TouristSpot.random(rnd));
                    working = list.toArray();
                    System.out.println("已生成 " + n + " 条数据。");
                    break;
                }
                case "2": {
                    if (list.isEmpty()) { System.out.println("列表为空，请先生成数据。"); break; }
                    for (TouristSpot spot : list.toArray()) System.out.println(spot);
                    break;
                }
                case "3": {
                    if (list.isEmpty()) { System.out.println("列表为空，请先生成数据。"); break; }
                    working = list.toArray();
                    TouristSpotSortUtils.quickSort(working, Comparator.comparingInt(TouristSpot::getSpotId));
                    System.out.println("排序后(按景点ID):");
                    for (TouristSpot spot : working) System.out.println(spot);
                    break;
                }
                case "4": {
                    if (list.isEmpty()) { System.out.println("列表为空，请先生成数据。"); break; }
                    working = list.toArray();
                    TouristSpotSortUtils.mergeSort(working, Comparator.comparingInt(TouristSpot::getSpotId));
                    System.out.println("排序后(按景点ID):");
                    for (TouristSpot spot : working) System.out.println(spot);
                    break;
                }
                case "5": {
                    if (list.isEmpty()) { System.out.println("列表为空，请先生成数据。"); break; }
                    // 查找前强制预排序
                    working = list.toArray();
                    TouristSpotSortUtils.mergeSort(working, Comparator.comparingInt(TouristSpot::getSpotId));
                    System.out.print("查找前的关键字序列: ");
                    System.out.println(Arrays.toString(
                            Arrays.stream(working).mapToInt(TouristSpot::getSpotId).toArray()
                    ));
                    System.out.print("请输入要查找的景点ID: ");
                    String s = sc.nextLine().trim();
                    int key;
                    try { key = Integer.parseInt(s); } catch (Exception e) { System.out.println("输入非法。"); break; }
                    int idx = TouristSpotSearchUtils.fibonacciSearchBySpotId(working, key);
                    if (idx >= 0) System.out.println("找到: " + working[idx]);
                    else System.out.println("未找到spotId=" + key);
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
        System.out.println("快速排序：选择一个基准元素，通过一趟排序将数组分成两部分，递归对两部分进行排序，每趟排序后输出当前景点ID序列。");
        System.out.println("归并排序：采用分治策略，将数组分成最小单元后合并，每趟排序后输出当前景点ID序列。");
        System.out.println("—— 查找设计思路 ——");
        System.out.println("斐波那契查找：基于黄金分割原理，使用斐波那契数列确定中间位置，适合均匀分布的数据，打印每次比较的对象与方向。");
    }
}