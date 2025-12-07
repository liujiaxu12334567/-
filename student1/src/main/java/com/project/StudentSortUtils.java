package com.project;

import java.util.Arrays;
import java.util.Comparator;

public class StudentSortUtils {
    // 希尔排序
    public static void shellSort(Student[] arr, Comparator<Student> cmp) {
        System.out.println("[希尔排序] 每一趟结果：");
        int n = arr.length;
        int pass = 0;
        
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                Student temp = arr[i];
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

    // 归并排序
    public static void mergeSort(Student[] arr, Comparator<Student> cmp) {
        System.out.println("[归并排序] 每一趟结果：");
        Student[] temp = new Student[arr.length];
        mergeSortHelper(arr, temp, 0, arr.length - 1, cmp, 0);
    }

    private static int mergeSortHelper(Student[] arr, Student[] temp, int left, int right, Comparator<Student> cmp, int pass) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            pass = mergeSortHelper(arr, temp, left, mid, cmp, pass);
            pass = mergeSortHelper(arr, temp, mid + 1, right, cmp, pass);
            merge(arr, temp, left, mid, right, cmp);
            pass++;
            printPass(arr, pass, "合并[" + left + "-" + mid + "]和[" + (mid + 1) + "-" + right + "]");
        }
        return pass;
    }

    private static void merge(Student[] arr, Student[] temp, int left, int mid, int right, Comparator<Student> cmp) {
        for (int i = left; i <= right; i++) {
            temp[i] = arr[i];
        }

        int i = left;
        int j = mid + 1;
        int k = left;

        while (i <= mid && j <= right) {
            if (cmp.compare(temp[i], temp[j]) <= 0) {
                arr[k++] = temp[i++];
            } else {
                arr[k++] = temp[j++];
            }
        }

        while (i <= mid) {
            arr[k++] = temp[i++];
        }

        while (j <= right) {
            arr[k++] = temp[j++];
        }
    }

    private static void printPass(Student[] arr, int pass, String info) {
        System.out.print("第" + pass + "趟(" + info + ")：");
        System.out.println(Arrays.toString(Arrays.stream(arr)
                .map(s -> s == null ? "null" : String.valueOf(s.getStudentId()))
                .toArray()));
    }
}
