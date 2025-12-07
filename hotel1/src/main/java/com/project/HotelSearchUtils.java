package com.project;

public class HotelSearchUtils {

    // 二分查找
    public static int binarySearch(Hotel[] arr, int n, int targetId) {
        System.out.println("\n========== 二分查找 (Binary Search) ==========");
        System.out.println("设计思路：在有序数组中通过中间元素快速定位");
        System.out.println("[二分查找] 比较过程：");
        System.out.println("查找目标 ID: " + targetId + "\n");

        int left = 0;
        int right = n - 1;
        int step = 0;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            int val = arr[mid].getHotelId();
            step++;
            System.out.printf("步骤%d: 比较 目标(%d) 与 位置(%d)元素(%d) -> ", step, targetId, mid, val);

            if (val == targetId) {
                System.out.println("相等，查找成功");
                System.out.println("✓ 找到元素：" + arr[mid]);
                System.out.println("=============================================\n");
                return mid;
            } else if (val < targetId) {
                System.out.println("目标更大，搜索右半部分");
                left = mid + 1;
            } else {
                System.out.println("目标更小，搜索左半部分");
                right = mid - 1;
            }
        }

        System.out.println("\n✗ 未找到，查找失败！ID " + targetId + " 不存在");
        System.out.println("=============================================\n");
        return -1;
    }
}
