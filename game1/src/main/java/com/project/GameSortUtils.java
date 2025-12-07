package com.project;

public class GameSortUtils {

    private static int mergeLevel = 0;  // 记录递归层级
    
    public static void mergeSort(Game[] arr, int left, int right, boolean showProcess) {
        if (showProcess && left == 0 && right == arr.length - 1) {
            System.out.println("\n========== 归并排序 (Merge Sort) ==========");
            System.out.println("设计思路：分治法，递归分割后合并\n");
            mergeLevel = 0;
        }

        if (left < right) {
            int mid = (left + right) / 2;
            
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
                    System.out.print(arr[k].getGameId());
                    if (k < mid) System.out.print(",");
                }
                System.out.print("] + [");
                for (int k = mid + 1; k <= right; k++) {
                    System.out.print(arr[k].getGameId());
                    if (k < right) System.out.print(",");
                }
                System.out.print("] → ");
            }
            
            merge(arr, left, mid, right);

            if (showProcess) {
                // 显示合并后的结果
                System.out.print("[");
                for (int k = left; k <= right; k++) {
                    System.out.print(arr[k].getGameId());
                    if (k < right) System.out.print(",");
                }
                System.out.println("]");
            }
        }

        if (showProcess && left == 0 && right == arr.length - 1) {
            System.out.println("\n最终有序序列:");
            for (int i = 0; i < arr.length; i++) {
                System.out.print(arr[i].getGameId() + " ");
            }
            System.out.println("\n==========================================\n");
        }
    }

    private static void merge(Game[] arr, int left, int mid, int right) {
        Game[] temp = new Game[right - left + 1];
        int i = left, j = mid + 1, k = 0;

        while (i <= mid && j <= right) {
            if (arr[i].getGameId() <= arr[j].getGameId()) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }

        while (i <= mid) temp[k++] = arr[i++];
        while (j <= right) temp[k++] = arr[j++];

        for (i = 0; i < temp.length; i++) {
            arr[left + i] = temp[i];
        }
    }

    public static void insertionSort(Game[] arr, int n) {
        System.out.println("\n========== 直接插入排序 (Insertion Sort) ==========");
        System.out.println("设计思路：将元素插入到已排序序列的适当位置\n");
        
        for (int i = 1; i < n; i++) {
            Game key = arr[i];
            int j = i - 1;
            System.out.println("第 " + i + " 趟：插入ID=" + key.getGameId());
            
            while (j >= 0 && arr[j].getGameId() > key.getGameId()) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
            
            System.out.print("  结果: ");
            for (int k = 0; k < n; k++) System.out.print(arr[k].getGameId() + " ");
            System.out.println();
        }
        System.out.println("==================================================\n");
    }
}
