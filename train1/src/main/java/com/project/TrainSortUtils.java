package com.project;

public class TrainSortUtils {

    public static void shellSort(TrainTicket[] arr, int n) {
        System.out.println("\n========== 希尔排序 (Shell Sort) ==========");
        System.out.println("设计思路：使用递减增量进行分组插入排序\n");

        int pass = 1;
        for (int gap = n / 2; gap > 0; gap /= 2) {
            System.out.println("第 " + pass + " 趟（gap=" + gap + "）:");
            for (int i = gap; i < n; i++) {
                TrainTicket temp = arr[i];
                int j;
                for (j = i; j >= gap && arr[j - gap].getTicketId() > temp.getTicketId(); j -= gap) {
                    arr[j] = arr[j - gap];
                }
                arr[j] = temp;
            }
            System.out.print("  结果: ");
            for (int k = 0; k < n; k++) System.out.print(arr[k].getTicketId() + " ");
            System.out.println();
            pass++;
        }
        System.out.println("==========================================\n");
    }

    public static void selectionSort(TrainTicket[] arr, int n) {
        System.out.println("\n========== 直接选择排序 (Selection Sort) ==========");
        System.out.println("设计思路：每次选择最小元素\n");
        
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j].getTicketId() < arr[minIdx].getTicketId()) {
                    minIdx = j;
                }
            }
            TrainTicket temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;
            
            System.out.println("第 " + (i + 1) + " 趟：选择最小ID=" + arr[i].getTicketId());
            System.out.print("  结果: ");
            for (int k = 0; k < n; k++) System.out.print(arr[k].getTicketId() + " ");
            System.out.println();
        }
        System.out.println("==================================================\n");
    }
}
