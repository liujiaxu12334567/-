package com.project;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Random;
import java.util.Scanner;

public class MainMusic {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rnd = new Random();

        SongSeqList list = new SongSeqList(16);
        boolean running = true;
        Song[] working = null;

        while (running) {
            System.out.println();
            System.out.println("==== 歌曲管理（数据结构IV大作业）====");
            System.out.println("1. 随机生成歌曲数据(>=10)");
            System.out.println("2. 显示当前列表");
            System.out.println("3. 直接插入排序(按id升序，打印每趟)");
            System.out.println("4. 冒泡排序(按id升序，打印每趟)");
            System.out.println("5. 斐波那契查找(按id，打印比较过程)");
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
                    for (int i = 0; i < n; i++) list.add(Song.random(rnd));
                    working = list.toArray();
                    System.out.println("已生成 " + n + " 条数据。");
                    break;
                }
                case "2": {
                    if (list.isEmpty()) { System.out.println("列表为空，请先生成数据。"); break; }
                    for (Song sng : list.toArray()) System.out.println(sng);
                    break;
                }
                case "3": {
                    if (list.isEmpty()) { System.out.println("列表为空，请先生成数据。"); break; }
                    working = list.toArray();
                    SongSortUtils.insertionSort(working, Comparator.comparingInt(Song::getId));
                    System.out.println("排序后(按id):");
                    for (Song sng : working) System.out.println(sng);
                    break;
                }
                case "4": {
                    if (list.isEmpty()) { System.out.println("列表为空，请先生成数据。"); break; }
                    working = list.toArray();
                    SongSortUtils.bubbleSort(working, Comparator.comparingInt(Song::getId));
                    System.out.println("排序后(按id):");
                    for (Song sng : working) System.out.println(sng);
                    break;
                }
                case "5": {
                    if (list.isEmpty()) { System.out.println("列表为空，请先生成数据。"); break; }
                    // 查找前强制预排序
                    working = list.toArray();
                    SongSortUtils.insertionSort(working, Comparator.comparingInt(Song::getId));
                    System.out.print("查找前的关键字序列: ");
                    System.out.println(Arrays.toString(
                            Arrays.stream(working).mapToInt(Song::getId).toArray()
                    ));
                    System.out.print("请输入要查找的id: ");
                    String s = sc.nextLine().trim();
                    int key;
                    try { key = Integer.parseInt(s); } catch (Exception e) { System.out.println("输入非法。"); break; }
                    int idx = SongSearchUtils.fibonacciSearchById(working, key);
                    if (idx >= 0) System.out.println("找到: " + working[idx]);
                    else System.out.println("未找到id=" + key);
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
        System.out.println("直接插入排序：从第二个元素起，将当前元素插入到前面已排序序列的正确位置；每趟输出当前id序列。");
        System.out.println("冒泡排序：相邻元素两两比较并交换，将较大者逐步冒到末尾；每趟输出当前id序列。");
        System.out.println("—— 查找设计思路 ——");
        System.out.println("斐波那契查找：构造斐波那契数分割点，按比较结果移动区间(左/右)，逐步缩小范围；打印每次比较的对象与方向。需要有序数组。");
    }
}
