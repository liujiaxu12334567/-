package com.project;

public class ShopSortUtils {

    public static void quickSort(ShopItem[] arr, int low, int high, boolean showProcess) {
        if (showProcess && low == 0) {
            System.out.println("\n========== 快速排序 (Quick Sort) ==========");
            System.out.println("设计思路：选择基准元素，分区后递归排序\n");
        }

        if (low < high) {
            int pi = partition(arr, low, high);
            if (showProcess) {
                System.out.print("分区结果: ");
                for (int i = 0; i < arr.length; i++) {
                    System.out.print(arr[i].getItemId() + " ");
                }
                System.out.println(" (基准:" + arr[pi].getItemId() + ")");
            }
            quickSort(arr, low, pi - 1, showProcess);
            quickSort(arr, pi + 1, high, showProcess);
        }

        if (showProcess && low == 0 && high == arr.length - 1) {
            System.out.println("\n最终结果:");
            for (int i = 0; i < arr.length; i++) {
                System.out.print(arr[i].getItemId() + " ");
            }
            System.out.println("\n==========================================\n");
        }
    }

    private static int partition(ShopItem[] arr, int low, int high) {
        int pivot = arr[high].getItemId();
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j].getItemId() < pivot) {
                i++;
                ShopItem temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        ShopItem temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        return i + 1;
    }

    public static void bubbleSort(ShopItem[] arr, int n) {
        System.out.println("\n========== 冒泡排序 (Bubble Sort) ==========");
        System.out.println("设计思路：相邻元素比较交换\n");

        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            System.out.println("第 " + (i + 1) + " 趟：");
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].getItemId() > arr[j + 1].getItemId()) {
                    ShopItem temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            System.out.print("  结果: ");
            for (int k = 0; k < n; k++) System.out.print(arr[k].getItemId() + " ");
            System.out.println();
            if (!swapped) break;
        }
        System.out.println("============================================\n");
    }
}
