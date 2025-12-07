package com.project;

public class SortUtil {

    // 冒泡排序
    public static void bubbleSort(Course[] arr, int n) {
        System.out.println("\n========== 冒泡排序 (Bubble Sort) ==========");
        System.out.println("设计思路：");
        System.out.println("1. 比较相邻的元素，如果前者大于后者则交换");
        System.out.println("2. 对每一对相邻元素做同样的工作");
        System.out.println("3. 每趟排序后，最大的元素会"冒泡"到末尾");
        System.out.println("4. 重复以上步骤，直到没有需要交换的元素");
        System.out.println("5. 时间复杂度：O(n²)\n");

        System.out.println("排序前:");
        for (int i = 0; i < n; i++) {
            System.out.println("  " + arr[i]);
        }
        System.out.println();

        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].getCourseId() > arr[j + 1].getCourseId()) {
                    Course temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }
            }

            System.out.println("第 " + (i + 1) + " 趟冒泡排序:");
            System.out.println("  本趟将最大元素移到位置 " + (n - i - 1));
            System.out.println("  当前结果:");
            for (int k = 0; k < n; k++) {
                System.out.println("    " + arr[k]);
            }
            System.out.println();

            if (!swapped) {
                System.out.println("  提前结束：数组已有序");
                break;
            }
        }

        System.out.println("排序完成！最终结果:");
        for (int i = 0; i < n; i++) {
            System.out.println("  " + arr[i]);
        }
        System.out.println("==========================================\n");
    }

    // 希尔排序
    public static void shellSort(Course[] arr, int n) {
        System.out.println("\n========== 希尔排序 (Shell Sort) ==========");
        System.out.println("设计思路：");
        System.out.println("1. 选择一个增量序列（gap）");
        System.out.println("2. 按增量分组，对每组进行插入排序");
        System.out.println("3. 逐步减小增量，重复步骤2");
        System.out.println("4. 当增量为1时，进行最后一次插入排序");
        System.out.println("5. 时间复杂度：O(n^1.3) ~ O(n²)\n");

        System.out.println("排序前:");
        for (int i = 0; i < n; i++) {
            System.out.println("  " + arr[i]);
        }
        System.out.println();

        int passCount = 0;
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                Course temp = arr[i];
                int j;
                for (j = i; j >= gap && arr[j - gap].getCourseId() > temp.getCourseId(); j -= gap) {
                    arr[j] = arr[j - gap];
                }
                arr[j] = temp;
            }

            passCount++;
            System.out.println("第 " + passCount + " 趟希尔排序:");
            System.out.println("  增量 gap = " + gap);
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
        System.out.println("==========================================\n");
    }
}
