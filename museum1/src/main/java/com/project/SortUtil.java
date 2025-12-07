package com.project;

public class SortUtil {

    // 直接选择排序
    public static void selectionSort(Exhibit[] arr, int n) {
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
                if (arr[j].getExhibitId() < arr[minIdx].getExhibitId()) {
                    minIdx = j;
                }
            }
            
            Exhibit temp = arr[minIdx];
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

    // 堆排序
    public static void heapSort(Exhibit[] arr, int n) {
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

        int passCount = 0;

        // 构建最大堆
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i, false);
        }

        // 一个个从堆中取出元素
        for (int i = n - 1; i > 0; i--) {
            Exhibit temp = arr[0];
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

    private static void heapify(Exhibit[] arr, int n, int i, boolean showProcess) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && arr[left].getExhibitId() > arr[largest].getExhibitId()) {
            largest = left;
        }

        if (right < n && arr[right].getExhibitId() > arr[largest].getExhibitId()) {
            largest = right;
        }

        if (largest != i) {
            Exhibit swap = arr[i];
            arr[i] = arr[largest];
            arr[largest] = swap;

            heapify(arr, n, largest, showProcess);
        }
    }
}
