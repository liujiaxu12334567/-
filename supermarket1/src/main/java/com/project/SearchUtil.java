package com.project;

public class SearchUtil {

    // 二分查找
    public static int binarySearch(Product[] arr, int n, int targetId) {
        System.out.println("\n========== 二分查找 (Binary Search) ==========");
        System.out.println("设计思路：");
        System.out.println("1. 要求：数组必须已排序");
        System.out.println("2. 每次比较中间元素，缩小一半查找范围");
        System.out.println("3. 时间复杂度：O(log n)\n");

        System.out.println("查找目标 ID: " + targetId);
        System.out.println("数据范围: [" + arr[0].getProductId() + ", " + arr[n-1].getProductId() + "]\n");

        int left = 0;
        int right = n - 1;
        int step = 1;

        // 先检查目标是否在范围外
        if (targetId < arr[left].getProductId()) {
            System.out.println("第 " + step + " 次比较:");
            System.out.println("  比较对象: " + arr[left]);
            System.out.println("  比较值: arr[0].id = " + arr[left].getProductId());
            System.out.println("  结果: 目标值 " + targetId + " < 最小值 " + arr[left].getProductId());
            System.out.println("✗ 查找失败！ID " + targetId + " 小于数组最小值");
            System.out.println("====================================================\n");
            return -1;
        }

        if (targetId > arr[right].getProductId()) {
            System.out.println("第 " + step + " 次比较:");
            System.out.println("  比较对象: " + arr[right]);
            System.out.println("  比较值: arr[" + right + "].id = " + arr[right].getProductId());
            System.out.println("  结果: 目标值 " + targetId + " > 最大值 " + arr[right].getProductId());
            System.out.println("✗ 查找失败！ID " + targetId + " 大于数组最大值");
            System.out.println("====================================================\n");
            return -1;
        }

        while (left <= right) {
            int mid = left + (right - left) / 2;

            System.out.println("第 " + step + " 次比较:");
            System.out.println("  当前查找范围: [" + left + ", " + right + "]");
            System.out.println("  中间位置: mid = " + mid);
            System.out.println("  比较对象: " + arr[mid]);
            System.out.println("  比较值: arr[" + mid + "].id = " + arr[mid].getProductId());

            if (arr[mid].getProductId() == targetId) {
                System.out.println("  结果: 目标值 " + targetId + " == " + arr[mid].getProductId());
                System.out.println("✓ 查找成功！在索引 " + mid + " 处找到");
                System.out.println("====================================================\n");
                return mid;
            } else if (arr[mid].getProductId() < targetId) {
                System.out.println("  结果: 目标值 " + targetId + " > " + arr[mid].getProductId() + "，继续在右半部分查找");
                System.out.println("  新范围: [" + (mid + 1) + ", " + right + "]\n");
                left = mid + 1;
            } else {
                System.out.println("  结果: 目标值 " + targetId + " < " + arr[mid].getProductId() + "，继续在左半部分查找");
                System.out.println("  新范围: [" + left + ", " + (mid - 1) + "]\n");
                right = mid - 1;
            }
            step++;
        }

        System.out.println("✗ 查找失败！ID " + targetId + " 不存在");
        System.out.println("====================================================\n");
        return -1;
    }
}
