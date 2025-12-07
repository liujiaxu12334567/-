package com.project;

import java.util.Arrays;
import java.util.Comparator;

public class TouristSpotSortUtils {
    // 快速排序
    public static void quickSort(TouristSpot[] arr, Comparator<TouristSpot> cmp) {
        System.out.println("[快速排序] 每一趟结果：");
        quickSortHelper(arr, 0, arr.length - 1, cmp, 1);
    }

    private static int quickSortHelper(TouristSpot[] arr, int low, int high, Comparator<TouristSpot> cmp, int pass) {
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

    private static int partition(TouristSpot[] arr, int low, int high, Comparator<TouristSpot> cmp) {
        TouristSpot pivot = arr[high];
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

    private static void swap(TouristSpot[] arr, int i, int j) {
        TouristSpot temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // 归并排序
    public static void mergeSort(TouristSpot[] arr, Comparator<TouristSpot> cmp) {
        System.out.println("[归并排序] 每一趟结果：");
        mergeSortHelper(arr, 0, arr.length - 1, cmp, 1);
    }

    private static int mergeSortHelper(TouristSpot[] arr, int left, int right, Comparator<TouristSpot> cmp, int pass) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            pass = mergeSortHelper(arr, left, mid, cmp, pass);
            pass = mergeSortHelper(arr, mid + 1, right, cmp, pass);
            merge(arr, left, mid, right, cmp);
            // 输出当前趟排序结果
            printPass(arr, pass);
            pass++;
        }
        return pass;
    }

    private static void merge(TouristSpot[] arr, int left, int mid, int right, Comparator<TouristSpot> cmp) {
        TouristSpot[] temp = new TouristSpot[right - left + 1];
        int i = left, j = mid + 1, k = 0;

        while (i <= mid && j <= right) {
            if (cmp.compare(arr[i], arr[j]) <= 0) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }

        while (i <= mid) {
            temp[k++] = arr[i++];
        }

        while (j <= right) {
            temp[k++] = arr[j++];
        }

        System.arraycopy(temp, 0, arr, left, temp.length);
    }

    private static void printPass(TouristSpot[] arr, int pass) {
        System.out.print("第" + pass + "趟：");
        System.out.println(Arrays.toString(Arrays.stream(arr)
                .map(spot -> spot == null ? "null" : String.valueOf(spot.getSpotId()))
                .toArray()));
    }
}