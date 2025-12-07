package com.project;

public class SearchUtil {

    // 斐波那契查找
    public static int fibonacciSearch(Course[] arr, int n, int targetId) {
        System.out.println("\n========== 斐波那契查找 (Fibonacci Search) ==========");
        System.out.println("设计思路：");
        System.out.println("1. 要求：数组必须已排序");
        System.out.println("2. 利用斐波那契数列的特性分割数组");
        System.out.println("3. 黄金分割原理，比二分查找更优");
        System.out.println("4. 时间复杂度：O(log n)\n");

        System.out.println("查找目标 ID: " + targetId);
        System.out.println("数据范围: [" + arr[0].getCourseId() + ", " + arr[n-1].getCourseId() + "]\n");

        // 生成斐波那契数列
        int[] fib = new int[50];
        fib[0] = 0;
        fib[1] = 1;
        for (int i = 2; i < 50; i++) {
            fib[i] = fib[i - 1] + fib[i - 2];
        }

        // 找到大于等于n的最小斐波那契数
        int k = 0;
        while (fib[k] < n) {
            k++;
        }

        // 创建临时数组
        Course[] temp = new Course[fib[k]];
        System.arraycopy(arr, 0, temp, 0, n);
        for (int i = n; i < fib[k]; i++) {
            temp[i] = arr[n - 1];
        }

        int left = 0;
        int right = n - 1;
        int step = 1;

        // 先检查目标是否在范围外
        if (targetId < arr[left].getCourseId()) {
            System.out.println("第 " + step + " 次比较:");
            System.out.println("  比较对象: " + arr[left]);
            System.out.println("  比较值: arr[0].id = " + arr[left].getCourseId());
            System.out.println("  结果: 目标值 " + targetId + " < 最小值 " + arr[left].getCourseId());
            System.out.println("✗ 查找失败！ID " + targetId + " 小于数组最小值");
            System.out.println("====================================================\n");
            return -1;
        }

        if (targetId > arr[right].getCourseId()) {
            System.out.println("第 " + step + " 次比较:");
            System.out.println("  比较对象: " + arr[right]);
            System.out.println("  比较值: arr[" + right + "].id = " + arr[right].getCourseId());
            System.out.println("  结果: 目标值 " + targetId + " > 最大值 " + arr[right].getCourseId());
            System.out.println("✗ 查找失败！ID " + targetId + " 大于数组最大值");
            System.out.println("====================================================\n");
            return -1;
        }

        while (left <= right) {
            int mid = left + fib[k - 1] - 1;
            if (mid > right) {
                mid = right;
            }

            System.out.println("第 " + step + " 次比较:");
            System.out.println("  当前查找范围: [" + left + ", " + right + "]");
            System.out.println("  斐波那契分割点: mid = " + mid + " (使用 fib[" + (k-1) + "] = " + fib[k-1] + ")");
            System.out.println("  比较对象: " + temp[mid]);
            System.out.println("  比较值: arr[" + mid + "].id = " + temp[mid].getCourseId());

            if (temp[mid].getCourseId() == targetId) {
                System.out.println("  结果: 目标值 " + targetId + " == " + temp[mid].getCourseId());
                if (mid < n) {
                    System.out.println("✓ 查找成功！在索引 " + mid + " 处找到");
                    System.out.println("====================================================\n");
                    return mid;
                } else {
                    System.out.println("✗ 查找失败！ID " + targetId + " 不存在（在扩展区域找到）");
                    System.out.println("====================================================\n");
                    return -1;
                }
            } else if (temp[mid].getCourseId() < targetId) {
                System.out.println("  结果: 目标值 " + targetId + " > " + temp[mid].getCourseId() + "，继续在右半部分查找");
                System.out.println("  新范围: [" + (mid + 1) + ", " + right + "]\n");
                left = mid + 1;
                k -= 2;
            } else {
                System.out.println("  结果: 目标值 " + targetId + " < " + temp[mid].getCourseId() + "，继续在左半部分查找");
                System.out.println("  新范围: [" + left + ", " + (mid - 1) + "]\n");
                right = mid - 1;
                k -= 1;
            }
            step++;
        }

        System.out.println("✗ 查找失败！ID " + targetId + " 不存在");
        System.out.println("====================================================\n");
        return -1;
    }
}
