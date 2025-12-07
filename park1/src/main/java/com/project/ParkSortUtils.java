package com.project;

public class ParkSortUtils {

    public static void selectionSort(ParkingSpot[] arr, int n) {
        System.out.println("\n========== 直接选择排序 (Selection Sort) ==========");
        System.out.println("设计思路：每次选择最小元素放到已排序序列末尾\n");
        
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j].getSpotId() < arr[minIdx].getSpotId()) {
                    minIdx = j;
                }
            }
            ParkingSpot temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;
            
            System.out.println("第 " + (i + 1) + " 趟：选择最小ID=" + arr[i].getSpotId());
            System.out.print("  结果: ");
            for (int k = 0; k < n; k++) System.out.print(arr[k].getSpotId() + " ");
            System.out.println();
        }
        System.out.println("==================================================\n");
    }

    public static void insertionSort(ParkingSpot[] arr, int n) {
        System.out.println("\n========== 直接插入排序 (Insertion Sort) ==========");
        System.out.println("设计思路：将元素逐个插入到已排序序列中\n");
        
        for (int i = 1; i < n; i++) {
            ParkingSpot key = arr[i];
            int j = i - 1;
            System.out.println("第 " + i + " 趟：插入ID=" + key.getSpotId());
            
            while (j >= 0 && arr[j].getSpotId() > key.getSpotId()) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
            
            System.out.print("  结果: ");
            for (int k = 0; k < n; k++) System.out.print(arr[k].getSpotId() + " ");
            System.out.println();
        }
        System.out.println("==================================================\n");
    }
}
