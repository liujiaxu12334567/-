package com.project;

import java.util.Arrays;
import java.util.Comparator;

public class OnlineCourseSortUtils {
    // 快速排序
    public static void quickSort(OnlineCourse[] arr, Comparator<OnlineCourse> cmp) {
        System.out.println("[快速排序] 每一趟结果：");
        quickSortHelper(arr, 0, arr.length - 1, cmp, 1);
    }

    private static int quickSortHelper(OnlineCourse[] arr, int low, int high, Comparator<OnlineCourse> cmp, int pass) {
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

    private static int partition(OnlineCourse[] arr, int low, int high, Comparator<OnlineCourse> cmp) {
        OnlineCourse pivot = arr[high];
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

    private static void swap(OnlineCourse[] arr, int i, int j) {
        OnlineCourse temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // 归并排序
    public static void mergeSort(OnlineCourse[] arr, Comparator<OnlineCourse> cmp) {
        System.out.println("[归并排序] 每一趟结果：");
        mergeSortHelper(arr, 0, arr.length - 1, cmp, 1);
    }

    private static int mergeSortHelper(OnlineCourse[] arr, int left, int right, Comparator<OnlineCourse> cmp, int pass) {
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

    private static void merge(OnlineCourse[] arr, int left, int mid, int right, Comparator<OnlineCourse> cmp) {
        OnlineCourse[] temp = new OnlineCourse[right - left + 1];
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

    private static void printPass(OnlineCourse[] arr, int pass) {
        System.out.print("第" + pass + "趟：");
        System.out.println(Arrays.toString(Arrays.stream(arr)
                .map(course -> course == null ? "null" : String.valueOf(course.getCourseId()))
                .toArray()));
    }
}