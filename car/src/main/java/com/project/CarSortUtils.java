package com.project;

import java.util.Arrays;
import java.util.Comparator;

public class CarSortUtils {
    // 归并排序
    public static void mergeSort(Car[] arr, Comparator<Car> cmp) {
        System.out.println("[归并排序] 每一趟结果：");
        Car[] temp = new Car[arr.length];
        mergeSortHelper(arr, temp, 0, arr.length - 1, cmp, 0);
    }

    private static int mergeSortHelper(Car[] arr, Car[] temp, int left, int right, Comparator<Car> cmp, int pass) {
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

    private static void merge(Car[] arr, Car[] temp, int left, int mid, int right, Comparator<Car> cmp) {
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

    // 直接选择排序
    public static void selectionSort(Car[] arr, Comparator<Car> cmp) {
        System.out.println("[直接选择排序] 每一趟结果：");
        int n = arr.length;
        
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (cmp.compare(arr[j], arr[minIdx]) < 0) {
                    minIdx = j;
                }
            }
            if (minIdx != i) {
                Car temp = arr[i];
                arr[i] = arr[minIdx];
                arr[minIdx] = temp;
            }
            printPass(arr, i + 1, "");
        }
    }

    private static void printPass(Car[] arr, int pass, String info) {
        if (info.isEmpty()) {
            System.out.print("第" + pass + "趟：");
        } else {
            System.out.print("第" + pass + "趟(" + info + ")：");
        }
        System.out.println(Arrays.toString(Arrays.stream(arr)
                .map(c -> c == null ? "null" : String.valueOf(c.getCarId()))
                .toArray()));
    }
}
