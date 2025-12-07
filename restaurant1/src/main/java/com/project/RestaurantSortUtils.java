package com.project;

public class RestaurantSortUtils {

    private static int passCount = 0;  // 趟数计数器

    // 快速排序
    public static void quickSort(Restaurant[] arr, int low, int high, boolean showProcess) {
        if (showProcess && low == 0 && high == arr.length - 1) {
            passCount = 0;  // 重置计数器
            System.out.println("\n========== 快速排序 (Quick Sort) ==========");
            System.out.println("设计思路：");
            System.out.println("1. 选择一个基准元素（pivot）");
            System.out.println("2. 将小于基准的元素放在左边，大于基准的元素放在右边");
            System.out.println("3. 递归地对左右两个子数组进行快速排序");
            System.out.println("4. 平均时间复杂度：O(n log n)\n");
            
            System.out.println("排序前:");
            for (int i = 0; i < arr.length; i++) {
                System.out.println("  " + arr[i]);
            }
            System.out.println();
        }

        if (low < high) {
            int pi = partition(arr, low, high, showProcess);
            if (showProcess) {
                passCount++;
                System.out.println("第 " + passCount + " 趟快速排序:");
                System.out.println("  基准元素: " + arr[pi]);
                System.out.println("  分区范围: [" + low + ", " + high + "]");
                System.out.println("  分区后结果:");
                for (int i = 0; i < arr.length; i++) {
                    System.out.println("    " + arr[i]);
                }
                System.out.println();
            }
            quickSort(arr, low, pi - 1, showProcess);
            quickSort(arr, pi + 1, high, showProcess);
        }

        if (showProcess && low == 0 && high == arr.length - 1) {
            System.out.println("排序完成！最终结果:");
            for (int i = 0; i < arr.length; i++) {
                System.out.println("  " + arr[i]);
            }
            System.out.println("==========================================\n");
        }
    }

    private static int partition(Restaurant[] arr, int low, int high, boolean showProcess) {
        int pivot = arr[high].getRestaurantId();
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j].getRestaurantId() < pivot) {
                i++;
                Restaurant temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        Restaurant temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

    // 直接选择排序
    public static void selectionSort(Restaurant[] arr, int n) {
        System.out.println("\n========== 直接选择排序 (Selection Sort) ==========");
        System.out.println("设计思路：");
        System.out.println("1. 在未排序序列中找到最小元素");
        System.out.println("2. 将其与未排序序列的第一个元素交换");
        System.out.println("3. 在剩余未排序元素中继续寻找最小元素");
        System.out.println("4. 重复步骤2-3，直到所有元素排序完毕\n");

        System.out.println("排序前:");
        for (int i = 0; i < n; i++) {
            System.out.println("  " + arr[i]);
        }
        System.out.println();

        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j].getRestaurantId() < arr[minIdx].getRestaurantId()) {
                    minIdx = j;
                }
            }
            
            Restaurant temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;

            System.out.println("第 " + (i + 1) + " 趟选择排序:");
            System.out.println("  选择的最小元素: " + arr[i]);
            System.out.println("  当前结果:");
            for (int k = 0; k < n; k++) {
                System.out.println("    " + arr[k]);
            }
            System.out.println();
        }
        
        System.out.println("排序完成！最终结果:");
        for (int i = 0; i < n; i++) {
            System.out.println("  " + arr[i]);
        }
        System.out.println("==================================================\n");
    }
}
