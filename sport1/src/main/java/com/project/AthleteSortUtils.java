package com.project;

public class AthleteSortUtils {

    public static void heapSort(Athlete[] arr, int n) {
        System.out.println("\n========== 堆排序 (Heap Sort) ==========");
        System.out.println("设计思路：构建最大堆，依次取出堆顶元素\n");

        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }

        System.out.println("初始最大堆:");
        for (int k = 0; k < n; k++) System.out.print(arr[k].getAthleteId() + " ");
        System.out.println("\n");

        for (int i = n - 1; i > 0; i--) {
            Athlete temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;
            heapify(arr, i, 0);

            System.out.println("第 " + (n - i) + " 趟：");
            System.out.print("  结果: ");
            for (int k = 0; k < n; k++) System.out.print(arr[k].getAthleteId() + " ");
            System.out.println();
        }
        System.out.println("==========================================\n");
    }

    private static void heapify(Athlete[] arr, int n, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && arr[left].getAthleteId() > arr[largest].getAthleteId()) {
            largest = left;
        }

        if (right < n && arr[right].getAthleteId() > arr[largest].getAthleteId()) {
            largest = right;
        }

        if (largest != i) {
            Athlete swap = arr[i];
            arr[i] = arr[largest];
            arr[largest] = swap;
            heapify(arr, n, largest);
        }
    }

    public static void shellSort(Athlete[] arr, int n) {
        System.out.println("\n========== 希尔排序 (Shell Sort) ==========");
        System.out.println("设计思路：插入排序的改进版，使用间隔序列\n");

        int pass = 1;
        for (int gap = n / 2; gap > 0; gap /= 2) {
            System.out.println("第 " + pass + " 趟（gap=" + gap + "）:");
            for (int i = gap; i < n; i++) {
                Athlete temp = arr[i];
                int j;
                for (j = i; j >= gap && arr[j - gap].getAthleteId() > temp.getAthleteId(); j -= gap) {
                    arr[j] = arr[j - gap];
                }
                arr[j] = temp;
            }
            System.out.print("  结果: ");
            for (int k = 0; k < n; k++) System.out.print(arr[k].getAthleteId() + " ");
            System.out.println();
            pass++;
        }
        System.out.println("==========================================\n");
    }
}
