package com.project;

import java.util.Arrays;
import java.util.Comparator;

public class StudentSortUtils {
    // 直接插入排序
    public static void directInsertSort(Student[] arr, Comparator<Student> cmp) {
        System.out.println("[直接插入排序] 每一趟结果：");
        int n = arr.length;
        for (int i = 1; i < n; ++i) {
            Student key = arr[i];
            int j = i - 1;
            while (j >= 0 && cmp.compare(arr[j], key) > 0) {
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            arr[j + 1] = key;
            printPass(arr, i);
        }
    }

    // 冒泡排序
    public static void bubbleSort(Student[] arr, Comparator<Student> cmp) {
        System.out.println("[冒泡排序] 每一趟结果：");
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (cmp.compare(arr[j], arr[j + 1]) > 0) {
                    // 交换arr[j]和arr[j+1]
                    Student temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            printPass(arr, i + 1);
            // 如果没有发生交换，说明已经有序
            if (!swapped) {
                break;
            }
        }
    }

    private static void printPass(Student[] arr, int pass) {
        System.out.print("第" + pass + "趟：");
        System.out.println(Arrays.toString(Arrays.stream(arr)
                .map(s -> s == null ? "null" : String.valueOf(s.getStudentId()))
                .toArray()));
    }
}