package com.project;

import java.util.Arrays;

public class HotelRoomSearchUtils {
    // 斐波那契查找
    public static int fibonacciSearchByRoomNumber(HotelRoom[] arr, int keyRoomNumber) {
        System.out.println("[斐波那契查找] 比较过程：");
        int n = arr.length;
        if (n == 0) {
            System.out.println("数组为空，查找失败");
            return -1;
        }

        // 生成斐波那契数列
        int[] fib = generateFibonacci(n);
        int k = 0;
        while (fib[k] - 1 < n) {
            k++;
        }

        // 创建扩展数组
        HotelRoom[] extendedArr = Arrays.copyOf(arr, fib[k] - 1);
        for (int i = n; i < fib[k] - 1; i++) {
            extendedArr[i] = arr[n - 1];
        }

        int left = 0;
        int right = n - 1;
        int step = 0;

        while (left <= right) {
            step++;
            int mid = left + fib[k - 1] - 1;
            
            // 确保mid不超出原数组范围
            mid = Math.min(mid, right);
            
            int val = extendedArr[mid].getRoomNumber();
            System.out.printf("步骤%d: 比较 目标(%d) 与 位置(%d)元素(%d) -> ", step, keyRoomNumber, mid, val);

            if (keyRoomNumber == val) {
                System.out.println("相等，查找成功");
                return mid;
            } else if (keyRoomNumber < val) {
                System.out.println("目标更小，左移区间");
                right = mid - 1;
                k--;
            } else {
                System.out.println("目标更大，右移区间");
                left = mid + 1;
                k -= 2;
            }
        }

        System.out.println("未找到，查找失败");
        return -1;
    }

    // 生成足够大的斐波那契数列
    private static int[] generateFibonacci(int max) {
        int[] fib = new int[max + 2];
        fib[0] = 0;
        fib[1] = 1;
        for (int i = 2; i < fib.length; i++) {
            fib[i] = fib[i - 1] + fib[i - 2];
        }
        return fib;
    }
}