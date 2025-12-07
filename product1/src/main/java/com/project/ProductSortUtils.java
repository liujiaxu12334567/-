package com.project;

import java.util.Arrays;
import java.util.Comparator;

public class ProductSortUtils {
    // 直接选择排序
    public static void selectionSort(Product[] arr, Comparator<Product> cmp) {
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
                Product temp = arr[i];
                arr[i] = arr[minIdx];
                arr[minIdx] = temp;
            }
            printPass(arr, i + 1);
        }
    }

    // 直接插入排序
    public static void insertionSort(Product[] arr, Comparator<Product> cmp) {
        System.out.println("[直接插入排序] 每一趟结果：");
        for (int i = 1; i < arr.length; i++) {
            Product key = arr[i];
            int j = i - 1;
            while (j >= 0 && cmp.compare(arr[j], key) > 0) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
            printPass(arr, i);
        }
    }

    private static void printPass(Product[] arr, int pass) {
        System.out.print("第" + pass + "趟：");
        System.out.println(Arrays.toString(Arrays.stream(arr)
                .map(p -> p == null ? "null" : String.valueOf(p.getProductId()))
                .toArray()));
    }
}
