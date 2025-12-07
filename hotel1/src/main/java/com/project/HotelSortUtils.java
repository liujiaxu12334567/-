package com.project;

public class HotelSortUtils {

    // 堆排序
    public static void heapSort(Hotel[] arr, int n) {
        System.out.println("\n========== 堆排序 (Heap Sort) ==========");
        System.out.println("设计思路：");
        System.out.println("1. 将数组构建成最大堆");
        System.out.println("2. 将堆顶元素（最大值）与末尾元素交换");
        System.out.println("3. 调整剩余元素重新构建最大堆");
        System.out.println("4. 重复步骤2-3，直到堆中只剩一个元素\n");

        // 构建初始最大堆
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }

        System.out.println("初始最大堆: ");
        for (int k = 0; k < n; k++) {
            System.out.print(arr[k].getHotelId() + " ");
        }
        System.out.println("\n");

        // 堆排序
        for (int i = n - 1; i > 0; i--) {
            Hotel temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            heapify(arr, i, 0);

            System.out.println("第 " + (n - i) + " 趟排序：");
            System.out.print("  结果: ");
            for (int k = 0; k < n; k++) {
                System.out.print(arr[k].getHotelId() + " ");
            }
            System.out.println();
        }
        System.out.println("==========================================\n");
    }

    private static void heapify(Hotel[] arr, int n, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && arr[left].getHotelId() > arr[largest].getHotelId()) {
            largest = left;
        }

        if (right < n && arr[right].getHotelId() > arr[largest].getHotelId()) {
            largest = right;
        }

        if (largest != i) {
            Hotel swap = arr[i];
            arr[i] = arr[largest];
            arr[largest] = swap;

            heapify(arr, n, largest);
        }
    }

    // 快速排序
    public static void quickSort(Hotel[] arr, int low, int high, boolean showProcess) {
        if (showProcess && low == 0) {
            System.out.println("\n========== 快速排序 (Quick Sort) ==========");
            System.out.println("设计思路：");
            System.out.println("1. 选择一个基准元素（pivot）");
            System.out.println("2. 将小于基准的元素放在左边，大于基准的元素放在右边");
            System.out.println("3. 递归地对左右两个子数组进行快速排序\n");
        }

        if (low < high) {
            int pi = partition(arr, low, high, showProcess);
            if (showProcess) {
                System.out.print("分区后结果: ");
                for (int i = 0; i < arr.length; i++) {
                    System.out.print(arr[i].getHotelId() + " ");
                }
                System.out.println(" (基准:" + arr[pi].getHotelId() + ")");
            }
            quickSort(arr, low, pi - 1, showProcess);
            quickSort(arr, pi + 1, high, showProcess);
        }

        if (showProcess && low == 0 && high == arr.length - 1) {
            System.out.println("\n最终排序结果:");
            for (int i = 0; i < arr.length; i++) {
                System.out.print(arr[i].getHotelId() + " ");
            }
            System.out.println("\n==========================================\n");
        }
    }

    private static int partition(Hotel[] arr, int low, int high, boolean showProcess) {
        int pivot = arr[high].getHotelId();
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j].getHotelId() < pivot) {
                i++;
                Hotel temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        Hotel temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }
}
