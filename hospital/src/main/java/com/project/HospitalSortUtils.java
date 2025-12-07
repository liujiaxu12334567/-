package com.project;

public class HospitalSortUtils {

    // 冒泡排序
    public static void bubbleSort(Hospital[] arr, int n) {
        System.out.println("\n========== 冒泡排序 (Bubble Sort) ==========");
        System.out.println("设计思路：");
        System.out.println("1. 比较相邻的元素，如果第一个比第二个大，就交换它们");
        System.out.println("2. 对每一对相邻元素做同样的工作，从开始第一对到结尾的最后一对");
        System.out.println("3. 这一轮结束后，最大的元素会被移到最后");
        System.out.println("4. 针对所有元素重复以上步骤，除了最后一个");
        System.out.println("5. 持续每次对越来越少的元素重复上面的步骤，直到没有任何一对需要比较\n");

        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            System.out.println("第 " + (i + 1) + " 趟排序：");
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].getHospitalId() > arr[j + 1].getHospitalId()) {
                    Hospital temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }
            // 输出本趟结果
            System.out.print("  结果: ");
            for (int k = 0; k < n; k++) {
                System.out.print(arr[k].getHospitalId() + " ");
            }
            System.out.println();
            if (!swapped) {
                System.out.println("  (本趟无交换，已有序)");
                break;
            }
        }
        System.out.println("==========================================\n");
    }

    // 直接插入排序
    public static void insertionSort(Hospital[] arr, int n) {
        System.out.println("\n========== 直接插入排序 (Insertion Sort) ==========");
        System.out.println("设计思路：");
        System.out.println("1. 将第一个元素视为已排序");
        System.out.println("2. 取出下一个元素，在已排序的元素序列中从后向前扫描");
        System.out.println("3. 如果该元素（已排序）大于新元素，将该元素移到下一位置");
        System.out.println("4. 重复步骤3，直到找到已排序的元素小于或等于新元素的位置");
        System.out.println("5. 将新元素插入到该位置后");
        System.out.println("6. 重复步骤2~5\n");

        for (int i = 1; i < n; i++) {
            Hospital key = arr[i];
            int j = i - 1;
            System.out.println("第 " + i + " 趟排序：插入元素 ID=" + key.getHospitalId());

            while (j >= 0 && arr[j].getHospitalId() > key.getHospitalId()) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;

            // 输出本趟结果
            System.out.print("  结果: ");
            for (int k = 0; k < n; k++) {
                System.out.print(arr[k].getHospitalId() + " ");
            }
            System.out.println();
        }
        System.out.println("==================================================\n");
    }
}
