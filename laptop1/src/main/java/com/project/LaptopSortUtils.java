package com.project;

public class LaptopSortUtils {

    private static int mergeLevel = 0;  // 记录递归层级
    
    public static void mergeSort(Laptop[] arr, int left, int right, boolean showProcess) {
        if (showProcess && left == 0 && right == arr.length - 1) {
            System.out.println("\n========== 归并排序 (Merge Sort) ==========");
            System.out.println("设计思路：分治法，递归分割后合并\n");
            mergeLevel = 0;
        }

        if (left < right) {
            int mid = left + (right - left) / 2;
            
            if (showProcess) {
                String indent = "  ".repeat(mergeLevel);
                System.out.println(indent + "→ 分割[" + left + ".." + right + "] 为 [" + left + ".." + mid + "] 和 [" + (mid+1) + ".." + right + "]");
                mergeLevel++;
            }
            
            mergeSort(arr, left, mid, showProcess);
            mergeSort(arr, mid + 1, right, showProcess);
            
            if (showProcess) {
                mergeLevel--;
                String indent = "  ".repeat(mergeLevel);
                System.out.print(indent + "← 合并[" + left + ".." + right + "]: ");
                // 显示合并前的两部分
                System.out.print("[");
                for (int k = left; k <= mid; k++) {
                    System.out.print(arr[k].getLaptopId());
                    if (k < mid) System.out.print(",");
                }
                System.out.print("] + [");
                for (int k = mid + 1; k <= right; k++) {
                    System.out.print(arr[k].getLaptopId());
                    if (k < right) System.out.print(",");
                }
                System.out.print("] → ");
            }
            
            merge(arr, left, mid, right);

            if (showProcess) {
                // 显示合并后的结果
                System.out.print("[");
                for (int k = left; k <= right; k++) {
                    System.out.print(arr[k].getLaptopId());
                    if (k < right) System.out.print(",");
                }
                System.out.println("]");
            }
        }

        if (showProcess && left == 0 && right == arr.length - 1) {
            System.out.println("\n最终有序序列:");
            for (int i = 0; i < arr.length; i++) {
                System.out.print(arr[i].getLaptopId() + " ");
            }
            System.out.println("\n==========================================\n");
        }
    }

    private static void merge(Laptop[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        Laptop[] L = new Laptop[n1];
        Laptop[] R = new Laptop[n2];

        for (int i = 0; i < n1; i++) L[i] = arr[left + i];
        for (int j = 0; j < n2; j++) R[j] = arr[mid + 1 + j];

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (L[i].getLaptopId() <= R[j].getLaptopId()) {
                arr[k++] = L[i++];
            } else {
                arr[k++] = R[j++];
            }
        }

        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    public static void insertionSort(Laptop[] arr, int n) {
        System.out.println("\n========== 直接插入排序 (Insertion Sort) ==========");
        System.out.println("设计思路：将元素插入到已排序序列\n");
        
        for (int i = 1; i < n; i++) {
            Laptop key = arr[i];
            int j = i - 1;
            System.out.println("第 " + i + " 趟：插入ID=" + key.getLaptopId());
            
            while (j >= 0 && arr[j].getLaptopId() > key.getLaptopId()) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
            
            System.out.print("  结果: ");
            for (int k = 0; k < n; k++) System.out.print(arr[k].getLaptopId() + " ");
            System.out.println();
        }
        System.out.println("==================================================\n");
    }
}
