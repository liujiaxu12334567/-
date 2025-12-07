package com.project;

public class SortUtil {

    public static void quickSort(SeqList list) {
        System.out.println("\n========== 快速排序过程 ==========");
        System.out.println("排序前:");
        list.display();
        
        GymMember[] arr = list.toArray();
        quickSortHelper(arr, 0, arr.length - 1, 1);
        
        for (int i = 0; i < arr.length; i++) {
            list.set(i, arr[i]);
        }
        
        System.out.println("\n排序完成！");
        list.display();
    }

    private static int quickSortHelper(GymMember[] arr, int low, int high, int pass) {
        if (low < high) {
            int pi = partition(arr, low, high);
            
            System.out.println("\n第 " + pass + " 趟快速排序结果 (基准=" + arr[pi].getMemberId() + "):");
            for (int i = 0; i < arr.length; i++) {
                System.out.println("  " + arr[i]);
            }
            
            pass = quickSortHelper(arr, low, pi - 1, pass + 1);
            pass = quickSortHelper(arr, pi + 1, high, pass);
        }
        return pass;
    }

    private static int partition(GymMember[] arr, int low, int high) {
        int pivot = arr[high].getMemberId();
        int i = low - 1;
        
        for (int j = low; j < high; j++) {
            if (arr[j].getMemberId() <= pivot) {
                i++;
                GymMember temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        
        GymMember temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;
        
        return i + 1;
    }

    public static void selectionSort(SeqList list) {
        System.out.println("\n========== 直接选择排序过程 ==========");
        System.out.println("排序前:");
        list.display();
        
        int n = list.size();
        
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (list.get(j).getMemberId() < list.get(minIdx).getMemberId()) {
                    minIdx = j;
                }
            }
            
            if (minIdx != i) {
                GymMember temp = list.get(i);
                list.set(i, list.get(minIdx));
                list.set(minIdx, temp);
            }
            
            System.out.println("\n第 " + (i + 1) + " 趟选择排序结果:");
            for (int k = 0; k < n; k++) {
                System.out.println("  " + list.get(k));
            }
        }
        
        System.out.println("\n排序完成！");
        list.display();
    }
}
