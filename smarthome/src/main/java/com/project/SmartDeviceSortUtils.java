package com.project;

import java.util.Arrays;
import java.util.Comparator;

public class SmartDeviceSortUtils {
    // 快速排序
    public static void quickSort(SmartDevice[] arr, Comparator<SmartDevice> cmp) {
        System.out.println("[快速排序] 每一趟结果：");
        quickSortHelper(arr, 0, arr.length - 1, cmp, 1);
    }

    private static int quickSortHelper(SmartDevice[] arr, int low, int high, Comparator<SmartDevice> cmp, int pass) {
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

    private static int partition(SmartDevice[] arr, int low, int high, Comparator<SmartDevice> cmp) {
        SmartDevice pivot = arr[high];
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

    private static void swap(SmartDevice[] arr, int i, int j) {
        SmartDevice temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // 堆排序
    public static void heapSort(SmartDevice[] arr, Comparator<SmartDevice> cmp) {
        System.out.println("[堆排序] 每一趟结果：");
        int n = arr.length;

        // 建堆
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i, cmp);
        }

        // 一个个从堆顶取出元素
        for (int i = n - 1; i > 0; i--) {
            // 将当前堆顶（最大值）与末尾元素交换
            SmartDevice temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;
            // 对剩余元素重新建堆
            heapify(arr, i, 0, cmp);
            // 输出每趟排序后的结果
            printPass(arr, n - i);
        }
    }

    private static void heapify(SmartDevice[] arr, int n, int i, Comparator<SmartDevice> cmp) {
        int largest = i; // 初始化最大值为根节点
        int left = 2 * i + 1; // 左子节点
        int right = 2 * i + 2; // 右子节点

        // 如果左子节点比根节点大
        if (left < n && cmp.compare(arr[left], arr[largest]) > 0) {
            largest = left;
        }

        // 如果右子节点比当前最大值大
        if (right < n && cmp.compare(arr[right], arr[largest]) > 0) {
            largest = right;
        }

        // 如果最大值不是根节点
        if (largest != i) {
            // 交换根节点和最大值节点
            SmartDevice swap = arr[i];
            arr[i] = arr[largest];
            arr[largest] = swap;
            // 递归地堆化受影响的子树
            heapify(arr, n, largest, cmp);
        }
    }

    private static void printPass(SmartDevice[] arr, int pass) {
        System.out.print("第" + pass + "趟：");
        System.out.println(Arrays.toString(Arrays.stream(arr)
                .map(device -> device == null ? "null" : String.valueOf(device.getDeviceId()))
                .toArray()));
    }
}