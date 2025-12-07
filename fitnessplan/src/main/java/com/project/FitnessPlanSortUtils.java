package com.project;

import java.util.Arrays;
import java.util.Comparator;

public class FitnessPlanSortUtils {
    // 快速排序
    public static void quickSort(FitnessPlan[] arr, Comparator<FitnessPlan> cmp) {
        System.out.println("[快速排序] 每一趟结果：");
        quickSortHelper(arr, 0, arr.length - 1, cmp, 1);
    }

    private static int quickSortHelper(FitnessPlan[] arr, int low, int high, Comparator<FitnessPlan> cmp, int pass) {
        if (low < high) {
            int pivotIndex = partition(arr, low, high, cmp);
            // 输出当前趟排序结果
            printPass(arr, pass);
            pass++;
            // 递归排序左子数组
            pass = quickSortHelper(arr, low, pivotIndex - 1, cmp, pass);
            // 递归排序右子数组
            pass = quickSortHelper(arr, pivotIndex + 1, high, cmp, pass);
        }
        return pass;
    }

    private static int partition(FitnessPlan[] arr, int low, int high, Comparator<FitnessPlan> cmp) {
        FitnessPlan pivot = arr[high];
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (cmp.compare(arr[j], pivot) <= 0) {
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, high);
        return i + 1;
    }

    private static void swap(FitnessPlan[] arr, int i, int j) {
        FitnessPlan temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // 堆排序
    public static void heapSort(FitnessPlan[] arr, Comparator<FitnessPlan> cmp) {
        System.out.println("[堆排序] 每一趟结果：");
        int n = arr.length;
        int pass = 1;

        // 构建最大堆
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i, cmp);
        }

        // 逐个提取元素
        for (int i = n - 1; i > 0; i--) {
            swap(arr, 0, i);
            heapify(arr, i, 0, cmp);
            // 输出当前趟排序结果
            printPass(arr, pass);
            pass++;
        }
    }

    private static void heapify(FitnessPlan[] arr, int n, int i, Comparator<FitnessPlan> cmp) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && cmp.compare(arr[left], arr[largest]) > 0) {
            largest = left;
        }

        if (right < n && cmp.compare(arr[right], arr[largest]) > 0) {
            largest = right;
        }

        if (largest != i) {
            swap(arr, i, largest);
            heapify(arr, n, largest, cmp);
        }
    }

    private static void printPass(FitnessPlan[] arr, int pass) {
        System.out.print("第" + pass + "趟：");
        System.out.println(Arrays.toString(Arrays.stream(arr)
                .map(plan -> plan == null ? "null" : String.valueOf(plan.getPlanId()))
                .toArray()));
    }
}