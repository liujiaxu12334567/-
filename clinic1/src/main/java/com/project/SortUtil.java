package com.project;

public class SortUtil {

    private static int passCount = 0;

    // 直接插入排序
    public static void insertionSort(Appointment[] arr, int n) {
        System.out.println("\n========== 直接插入排序 (Insertion Sort) ==========");
        System.out.println("设计思路：");
        System.out.println("1. 将第一个元素视为已排序序列");
        System.out.println("2. 取出下一个元素，在已排序序列中从后向前扫描");
        System.out.println("3. 如果已排序元素大于新元素，将该元素移到下一位置");
        System.out.println("4. 重复步骤3，直到找到已排序元素小于或等于新元素的位置");
        System.out.println("5. 将新元素插入到该位置后\n");

        System.out.println("排序前:");
        for (int i = 0; i < n; i++) {
            System.out.println("  " + arr[i]);
        }
        System.out.println();

        for (int i = 1; i < n; i++) {
            Appointment key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j].getAppointmentId() > key.getAppointmentId()) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;

            System.out.println("第 " + i + " 趟插入排序:");
            System.out.println("  插入元素: " + key);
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
        System.out.println("==========================================\n");
    }

    // 快速排序
    public static void quickSort(Appointment[] arr, int low, int high, boolean showProcess) {
        if (showProcess && low == 0 && high == arr.length - 1) {
            passCount = 0;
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

    private static int partition(Appointment[] arr, int low, int high, boolean showProcess) {
        int pivot = arr[high].getAppointmentId();
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j].getAppointmentId() < pivot) {
                i++;
                Appointment temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        Appointment temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }
}
