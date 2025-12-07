package com.project;

import java.util.Arrays;
import java.util.Comparator;

public class ProductSortUtils {
    // 直接选择排序
    public static void directSelectSort(Product[] arr, Comparator<Product> cmp) {
        System.out.println("[直接选择排序] 每一趟结果：");
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (cmp.compare(arr[j], arr[minIdx]) < 0) {
                    minIdx = j;
                }
            }
            // 交换找到的最小元素与当前位置的元素
            Product temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;
            printPass(arr, i + 1);
        }
    }

    // 希尔排序
    public static void shellSort(Product[] arr, Comparator<Product> cmp) {
        System.out.println("[希尔排序] 每一趟结果：");
        int n = arr.length;
        int gap = n / 2;
        int pass = 0;
        while (gap > 0) {
            for (int i = gap; i < n; i++) {
                Product temp = arr[i];
                int j = i;
                while (j >= gap && cmp.compare(arr[j - gap], temp) > 0) {
                    arr[j] = arr[j - gap];
                    j -= gap;
                }
                arr[j] = temp;
            }
            pass++;
            printPass(arr, pass);
            gap /= 2;
        }
    }

    private static void printPass(Product[] arr, int pass) {
        System.out.print("第" + pass + "趟：");
        System.out.println(Arrays.toString(Arrays.stream(arr)
                .map(p -> p == null ? "null" : String.valueOf(p.getProductId()))
                .toArray()));
    }
}