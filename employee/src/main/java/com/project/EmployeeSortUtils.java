package com.project;

import java.util.Arrays;
import java.util.Comparator;

public class EmployeeSortUtils {
    // 归并排序
    public static void mergeSort(Employee[] arr, Comparator<Employee> cmp) {
        System.out.println("[归并排序] 每一趟结果：");
        mergeSortHelper(arr, 0, arr.length - 1, cmp);
    }

    private static void mergeSortHelper(Employee[] arr, int left, int right, Comparator<Employee> cmp) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSortHelper(arr, left, mid, cmp);
            mergeSortHelper(arr, mid + 1, right, cmp);
            merge(arr, left, mid, right, cmp);
            // 输出每趟合并后的结果
            printPass(arr, 1);
        }
    }

    private static void merge(Employee[] arr, int left, int mid, int right, Comparator<Employee> cmp) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        // 创建临时数组
        Employee[] L = new Employee[n1];
        Employee[] R = new Employee[n2];

        // 复制数据到临时数组
        for (int i = 0; i < n1; ++i)
            L[i] = arr[left + i];
        for (int j = 0; j < n2; ++j)
            R[j] = arr[mid + 1 + j];

        // 合并临时数组
        int i = 0, j = 0;
        int k = left;
        while (i < n1 && j < n2) {
            if (cmp.compare(L[i], R[j]) <= 0) {
                arr[k] = L[i];
                i++;
            } else {
                arr[k] = R[j];
                j++;
            }
            k++;
        }

        // 复制L[]的剩余元素
        while (i < n1) {
            arr[k] = L[i];
            i++;
            k++;
        }

        // 复制R[]的剩余元素
        while (j < n2) {
            arr[k] = R[j];
            j++;
            k++;
        }
    }

    // 堆排序
    public static void heapSort(Employee[] arr, Comparator<Employee> cmp) {
        System.out.println("[堆排序] 每一趟结果：");
        int n = arr.length;

        // 建堆
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i, cmp);
        }

        // 一个个从堆顶取出元素
        for (int i = n - 1; i > 0; i--) {
            // 将当前堆顶（最大值）与末尾元素交换
            Employee temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;
            // 对剩余元素重新建堆
            heapify(arr, i, 0, cmp);
            // 输出每趟排序后的结果
            printPass(arr, n - i);
        }
    }

    private static void heapify(Employee[] arr, int n, int i, Comparator<Employee> cmp) {
        int largest = i; // 初始化最大值为根节点
        int left = 2 * i + 1; // 左子节点
        int right = 2 * i + 2; // 右子节点

        // 如果左子节点比根节点大
        if (left < n && cmp.compare(arr[left], arr[largest]) > 0) {
            largest = left;
        }

        // 如果右子节点比当前最大值大
        if (right < n && cmp.compare(arr[right], arr[largest]) > 0) {
            largest = right;
        }

        // 如果最大值不是根节点
        if (largest != i) {
            // 交换根节点和最大值节点
            Employee swap = arr[i];
            arr[i] = arr[largest];
            arr[largest] = swap;
            // 递归地堆化受影响的子树
            heapify(arr, n, largest, cmp);
        }
    }

    private static void printPass(Employee[] arr, int pass) {
        System.out.print("第" + pass + "趟：");
        System.out.println(Arrays.toString(Arrays.stream(arr)
                .map(e -> e == null ? "null" : String.valueOf(e.getEmployeeId()))
                .toArray()));
    }
}