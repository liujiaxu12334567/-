package com.project;

public class LibrarySortUtils {

    // 希尔排序
    public static void shellSort(LibraryBook[] arr, int n) {
        System.out.println("\n========== 希尔排序 (Shell Sort) ==========");
        System.out.println("设计思路：");
        System.out.println("1. 希尔排序是插入排序的改进版");
        System.out.println("2. 将数组按增量gap分组，对每组进行插入排序");
        System.out.println("3. 逐步缩小增量gap，最后gap=1时为普通插入排序");
        System.out.println("4. 通过预排序使数组基本有序，提高效率\n");

        int pass = 1;
        for (int gap = n / 2; gap > 0; gap /= 2) {
            System.out.println("第 " + pass + " 趟排序（增量gap=" + gap + "）:");
            for (int i = gap; i < n; i++) {
                LibraryBook temp = arr[i];
                int j;
                for (j = i; j >= gap && arr[j - gap].getBookId() > temp.getBookId(); j -= gap) {
                    arr[j] = arr[j - gap];
                }
                arr[j] = temp;
            }
            System.out.print("  结果: ");
            for (int k = 0; k < n; k++) {
                System.out.print(arr[k].getBookId() + " ");
            }
            System.out.println();
            pass++;
        }
        System.out.println("==========================================\n");
    }

    // 归并排序
    public static void mergeSort(LibraryBook[] arr, int left, int right, boolean showProcess) {
        if (showProcess && left == 0 && right == arr.length - 1) {
            System.out.println("\n========== 归并排序 (Merge Sort) ==========");
            System.out.println("设计思路：");
            System.out.println("1. 分治法：将数组分成两半");
            System.out.println("2. 递归地对两半分别排序");
            System.out.println("3. 将两个有序数组合并成一个有序数组");
            System.out.println("4. 时间复杂度：O(n log n)，稳定排序\n");
        }

        if (left < right) {
            int mid = (left + right) / 2;
            mergeSort(arr, left, mid, false);
            mergeSort(arr, mid + 1, right, false);
            merge(arr, left, mid, right);

            if (showProcess) {
                System.out.print("合并[" + left + ".." + right + "]: ");
                for (int k = left; k <= right; k++) {
                    System.out.print(arr[k].getBookId() + " ");
                }
                System.out.println();
            }
        }

        if (showProcess && left == 0 && right == arr.length - 1) {
            System.out.println("\n最终排序结果:");
            for (int i = 0; i < arr.length; i++) {
                System.out.print(arr[i].getBookId() + " ");
            }
            System.out.println("\n==========================================\n");
        }
    }

    private static void merge(LibraryBook[] arr, int left, int mid, int right) {
        LibraryBook[] temp = new LibraryBook[right - left + 1];
        int i = left, j = mid + 1, k = 0;

        while (i <= mid && j <= right) {
            if (arr[i].getBookId() <= arr[j].getBookId()) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }

        while (i <= mid) {
            temp[k++] = arr[i++];
        }

        while (j <= right) {
            temp[k++] = arr[j++];
        }

        for (i = 0; i < temp.length; i++) {
            arr[left + i] = temp[i];
        }
    }
}
