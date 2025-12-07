package com.project;

public class SortUtil {

    private static int passCount = 0;

    // 堆排序
    public static void heapSort(Product[] arr, int n) {
        System.out.println("\n========== 堆排序 (Heap Sort) ==========");
        System.out.println("设计思路：");
        System.out.println("1. 将数组构建成最大堆");
        System.out.println("2. 将堆顶元素（最大值）与末尾元素交换");
        System.out.println("3. 调整剩余元素为最大堆");
        System.out.println("4. 重复步骤2-3，直到所有元素排序完毕");
        System.out.println("5. 时间复杂度：O(n log n)\n");

        System.out.println("排序前:");
        for (int i = 0; i < n; i++) {
            System.out.println("  " + arr[i]);
        }
        System.out.println();

        passCount = 0;

        // 构建最大堆
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i, true);
        }

        // 一个个从堆中取出元素
        for (int i = n - 1; i > 0; i--) {
            Product temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            passCount++;
            System.out.println("第 " + passCount + " 趟堆排序:");
            System.out.println("  将堆顶元素 " + arr[i] + " 放到位置 " + i);
            System.out.println("  当前结果:");
            for (int k = 0; k < n; k++) {
                System.out.println("    " + arr[k]);
            }
            System.out.println();

            heapify(arr, i, 0, false);
        }

        System.out.println("排序完成！最终结果:");
        for (int i = 0; i < n; i++) {
            System.out.println("  " + arr[i]);
        }
        System.out.println("==========================================\n");
    }

    private static void heapify(Product[] arr, int n, int i, boolean showProcess) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && arr[left].getProductId() > arr[largest].getProductId()) {
            largest = left;
        }

        if (right < n && arr[right].getProductId() > arr[largest].getProductId()) {
            largest = right;
        }

        if (largest != i) {
            Product swap = arr[i];
            arr[i] = arr[largest];
            arr[largest] = swap;

            heapify(arr, n, largest, showProcess);
        }
    }

    // 归并排序
    public static void mergeSort(Product[] arr, int left, int right, boolean showProcess) {
        if (showProcess && left == 0 && right == arr.length - 1) {
            passCount = 0;
            System.out.println("\n========== 归并排序 (Merge Sort) ==========");
            System.out.println("设计思路：");
            System.out.println("1. 将数组分成两半");
            System.out.println("2. 递归地对两半进行归并排序");
            System.out.println("3. 合并两个已排序的子数组");
            System.out.println("4. 时间复杂度：O(n log n)\n");

            System.out.println("排序前:");
            for (int i = 0; i < arr.length; i++) {
                System.out.println("  " + arr[i]);
            }
            System.out.println();
        }

        if (left < right) {
            int mid = (left + right) / 2;
            mergeSort(arr, left, mid, showProcess);
            mergeSort(arr, mid + 1, right, showProcess);
            merge(arr, left, mid, right, showProcess);
        }

        if (showProcess && left == 0 && right == arr.length - 1) {
            System.out.println("排序完成！最终结果:");
            for (int i = 0; i < arr.length; i++) {
                System.out.println("  " + arr[i]);
            }
            System.out.println("==========================================\n");
        }
    }

    private static void merge(Product[] arr, int left, int mid, int right, boolean showProcess) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        Product[] L = new Product[n1];
        Product[] R = new Product[n2];

        for (int i = 0; i < n1; i++) {
            L[i] = arr[left + i];
        }
        for (int j = 0; j < n2; j++) {
            R[j] = arr[mid + 1 + j];
        }

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (L[i].getProductId() <= R[j].getProductId()) {
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            arr[k] = L[i];
            i++;
            k++;
        }

        while (j < n2) {
            arr[k] = R[j];
            j++;
            k++;
        }

        if (showProcess) {
            passCount++;
            System.out.println("第 " + passCount + " 趟归并排序:");
            System.out.println("  合并范围: [" + left + ", " + mid + "] 和 [" + (mid + 1) + ", " + right + "]");
            System.out.println("  合并后结果:");
            for (int m = 0; m < arr.length; m++) {
                System.out.println("    " + arr[m]);
            }
            System.out.println();
        }
    }
}
