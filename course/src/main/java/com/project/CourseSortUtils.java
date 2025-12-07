package com.project;

import java.util.Arrays;
import java.util.Comparator;

public class CourseSortUtils {
    // 希尔排序
    public static void shellSort(Course[] arr, Comparator<Course> cmp) {
        System.out.println("[希尔排序] 每一趟结果：");
        int n = arr.length;
        int pass = 0;
        
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                Course temp = arr[i];
                int j = i;
                while (j >= gap && cmp.compare(arr[j - gap], temp) > 0) {
                    arr[j] = arr[j - gap];
                    j -= gap;
                }
                arr[j] = temp;
            }
            pass++;
            printPass(arr, pass, "gap=" + gap);
        }
    }

    // 直接插入排序
    public static void insertionSort(Course[] arr, Comparator<Course> cmp) {
        System.out.println("[直接插入排序] 每一趟结果：");
        for (int i = 1; i < arr.length; i++) {
            Course key = arr[i];
            int j = i - 1;
            while (j >= 0 && cmp.compare(arr[j], key) > 0) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
            printPass(arr, i, "");
        }
    }

    private static void printPass(Course[] arr, int pass, String info) {
        if (info.isEmpty()) {
            System.out.print("第" + pass + "趟：");
        } else {
            System.out.print("第" + pass + "趟(" + info + ")：");
        }
        System.out.println(Arrays.toString(Arrays.stream(arr)
                .map(c -> c == null ? "null" : String.valueOf(c.getCourseId()))
                .toArray()));
    }
}
