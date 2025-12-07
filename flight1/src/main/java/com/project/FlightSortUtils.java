package com.project;

public class FlightSortUtils {

    public static void insertionSort(Flight[] arr, int n) {
        System.out.println("\n========== 直接插入排序 (Insertion Sort) ==========");
        System.out.println("设计思路：将每个元素插入到已排序序列的适当位置\n");
        
        for (int i = 1; i < n; i++) {
            Flight key = arr[i];
            int j = i - 1;
            System.out.println("第 " + i + " 趟：插入ID=" + key.getFlightId());
            
            while (j >= 0 && arr[j].getFlightId() > key.getFlightId()) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
            
            System.out.print("  结果: ");
            for (int k = 0; k < n; k++) System.out.print(arr[k].getFlightId() + " ");
            System.out.println();
        }
        System.out.println("==================================================\n");
    }

    public static void selectionSort(Flight[] arr, int n) {
        System.out.println("\n========== 直接选择排序 (Selection Sort) ==========");
        System.out.println("设计思路：每次选择最小元素放到前面\n");
        
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j].getFlightId() < arr[minIdx].getFlightId()) {
                    minIdx = j;
                }
            }
            Flight temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;
            
            System.out.println("第 " + (i + 1) + " 趟：选择最小ID=" + arr[i].getFlightId());
            System.out.print("  结果: ");
            for (int k = 0; k < n; k++) System.out.print(arr[k].getFlightId() + " ");
            System.out.println();
        }
        System.out.println("==================================================\n");
    }
}
