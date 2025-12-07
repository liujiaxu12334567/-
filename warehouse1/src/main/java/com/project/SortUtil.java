package com.project;

/**
 * 排序工具类
 * 实现：希尔排序、直接插入排序
 */
public class SortUtil {

    /**
     * 希尔排序（按warehouseId从小到大）
     */
    public static void shellSort(LinkedList list) {
        System.out.println("\n========== 希尔排序过程 ==========");
        System.out.println("排序前:");
        list.display();
        
        Warehouse[] arr = list.toArray();
        int n = arr.length;
        int pass = 1;
        
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                Warehouse temp = arr[i];
                int j = i;
                
                while (j >= gap && arr[j - gap].getWarehouseId() > temp.getWarehouseId()) {
                    arr[j] = arr[j - gap];
                    j -= gap;
                }
                arr[j] = temp;
            }
            
            System.out.println("\n第 " + pass + " 趟希尔排序结果 (gap=" + gap + "):");
            for (int k = 0; k < n; k++) {
                System.out.println("  " + arr[k]);
            }
            pass++;
        }
        
        list.fromArray(arr);
        System.out.println("\n排序完成！");
        list.display();
    }

    /**
     * 直接插入排序（按warehouseId从小到大）
     */
    public static void insertionSort(LinkedList list) {
        System.out.println("\n========== 直接插入排序过程 ==========");
        System.out.println("排序前:");
        list.display();
        
        Warehouse[] arr = list.toArray();
        int n = arr.length;
        
        for (int i = 1; i < n; i++) {
            Warehouse key = arr[i];
            int j = i - 1;
            
            while (j >= 0 && arr[j].getWarehouseId() > key.getWarehouseId()) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
            
            System.out.println("\n第 " + i + " 趟插入排序结果:");
            for (int k = 0; k < n; k++) {
                System.out.println("  " + arr[k]);
            }
        }
        
        list.fromArray(arr);
        System.out.println("\n排序完成！");
        list.display();
    }
}
