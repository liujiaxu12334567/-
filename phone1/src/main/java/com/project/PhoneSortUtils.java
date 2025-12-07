package com.project;

public class PhoneSortUtils {

    public static void quickSort(Phone[] arr, int low, int high, boolean showProcess) {
        if (showProcess && low == 0) {
            System.out.println("\n========== 快速排序 (Quick Sort) ==========");
            System.out.println("设计思路：选择基准元素，分区后递归排序\n");
        }

        if (low < high) {
            int pi = partition(arr, low, high);
            if (showProcess) {
                System.out.print("分区结果: ");
                for (int i = 0; i < arr.length; i++) {
                    System.out.print(arr[i].getPhoneId() + " ");
                }
                System.out.println(" (基准:" + arr[pi].getPhoneId() + ")");
            }
            quickSort(arr, low, pi - 1, showProcess);
            quickSort(arr, pi + 1, high, showProcess);
        }

        if (showProcess && low == 0 && high == arr.length - 1) {
            System.out.println("\n最终结果:");
            for (int i = 0; i < arr.length; i++) {
                System.out.print(arr[i].getPhoneId() + " ");
            }
            System.out.println("\n==========================================\n");
        }
    }

    private static int partition(Phone[] arr, int low, int high) {
        int pivot = arr[high].getPhoneId();
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j].getPhoneId() < pivot) {
                i++;
                Phone temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        Phone temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }

    public static void bubbleSort(Phone[] arr, int n) {
        System.out.println("\n========== 冒泡排序 (Bubble Sort) ==========");
        System.out.println("设计思路：相邻元素比较交换\n");

        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            System.out.println("第 " + (i + 1) + " 趟：");
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].getPhoneId() > arr[j + 1].getPhoneId()) {
                    Phone temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            System.out.print("  结果: ");
            for (int k = 0; k < n; k++) System.out.print(arr[k].getPhoneId() + " ");
            System.out.println();
            if (!swapped) break;
        }
        System.out.println("============================================\n");
    }
}
