package com.project;

/**
 * 排序工具类
 * 实现：归并排序、冒泡排序
 */
public class SortUtil {

    /**
     * 归并排序（按cinemaId从小到大）
     */
    public static void mergeSort(SeqList list) {
        System.out.println("\n========== 归并排序过程 ==========");
        System.out.println("排序前:");
        list.display();
        
        Cinema[] arr = list.toArray();
        Cinema[] temp = new Cinema[arr.length];
        mergeSortHelper(arr, temp, 0, arr.length - 1, 1);
        
        // 将排序结果写回顺序表
        for (int i = 0; i < arr.length; i++) {
            list.set(i, arr[i]);
        }
        
        System.out.println("\n排序完成！");
        list.display();
    }

    private static int mergeSortHelper(Cinema[] arr, Cinema[] temp, int left, int right, int pass) {
        if (left >= right) {
            return pass;
        }
        
        int mid = left + (right - left) / 2;
        pass = mergeSortHelper(arr, temp, left, mid, pass);
        pass = mergeSortHelper(arr, temp, mid + 1, right, pass);
        
        // 合并
        merge(arr, temp, left, mid, right);
        
        // 输出本趟结果
        System.out.println("\n第 " + pass + " 趟归并排序结果:");
        for (int i = 0; i < arr.length; i++) {
            System.out.println("  " + arr[i]);
        }
        
        return pass + 1;
    }

    private static void merge(Cinema[] arr, Cinema[] temp, int left, int mid, int right) {
        int i = left;
        int j = mid + 1;
        int k = left;
        
        while (i <= mid && j <= right) {
            if (arr[i].getCinemaId() <= arr[j].getCinemaId()) {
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
        
        for (i = left; i <= right; i++) {
            arr[i] = temp[i];
        }
    }

    /**
     * 冒泡排序（按cinemaId从小到大）
     */
    public static void bubbleSort(SeqList list) {
        System.out.println("\n========== 冒泡排序过程 ==========");
        System.out.println("排序前:");
        list.display();
        
        int n = list.size();
        boolean swapped;
        
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            
            for (int j = 0; j < n - 1 - i; j++) {
                if (list.get(j).getCinemaId() > list.get(j + 1).getCinemaId()) {
                    // 交换
                    Cinema temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                    swapped = true;
                }
            }
            
            // 输出每趟结果
            System.out.println("\n第 " + (i + 1) + " 趟冒泡排序结果:");
            for (int k = 0; k < n; k++) {
                System.out.println("  " + list.get(k));
            }
            
            // 如果没有交换，说明已经有序
            if (!swapped) {
                System.out.println("(已有序，提前结束)");
                break;
            }
        }
        
        System.out.println("\n排序完成！");
        list.display();
    }
}
