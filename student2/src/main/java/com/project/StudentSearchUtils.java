package com.project;

public class StudentSearchUtils {
    // 二分查找
    public static int binarySearchByStudentId(Student[] arr, int keyStudentId) {
        System.out.println("[二分查找] 比较过程：");
        int left = 0;
        int right = arr.length - 1;
        int step = 0;

        while (left <= right) {
            int mid = left + (right - left) / 2;
            int val = arr[mid].getStudentId();
            step++;
            System.out.printf("步骤%d: 比较 目标(%d) 与 位置(%d)元素(%d) -> ", step, keyStudentId, mid, val);

            if (keyStudentId == val) {
                System.out.println("相等，查找成功");
                return mid;
            } else if (keyStudentId < val) {
                System.out.println("目标更小，左移区间");
                right = mid - 1;
            } else {
                System.out.println("目标更大，右移区间");
                left = mid + 1;
            }
        }

        System.out.println("未找到，查找失败");
        return -1;
    }
}