package com.project;

public class BankSortUtils {

    public static void bubbleSort(BankAccount[] arr, int n) {
        System.out.println("\n========== 冒泡排序 (Bubble Sort) ==========");
        System.out.println("设计思路：比较相邻元素，交换位置\n");

        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            System.out.println("第 " + (i + 1) + " 趟：");
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].getAccountId() > arr[j + 1].getAccountId()) {
                    BankAccount temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            System.out.print("  结果: ");
            for (int k = 0; k < n; k++) System.out.print(arr[k].getAccountId() + " ");
            System.out.println();
            if (!swapped) {
                System.out.println("  (已有序)");
                break;
            }
        }
        System.out.println("============================================\n");
    }

    public static void shellSort(BankAccount[] arr, int n) {
        System.out.println("\n========== 希尔排序 (Shell Sort) ==========");
        System.out.println("设计思路：使用递减增量序列进行插入排序\n");

        int pass = 1;
        for (int gap = n / 2; gap > 0; gap /= 2) {
            System.out.println("第 " + pass + " 趟（gap=" + gap + "）:");
            for (int i = gap; i < n; i++) {
                BankAccount temp = arr[i];
                int j;
                for (j = i; j >= gap && arr[j - gap].getAccountId() > temp.getAccountId(); j -= gap) {
                    arr[j] = arr[j - gap];
                }
                arr[j] = temp;
            }
            System.out.print("  结果: ");
            for (int k = 0; k < n; k++) System.out.print(arr[k].getAccountId() + " ");
            System.out.println();
            pass++;
        }
        System.out.println("==========================================\n");
    }
}
