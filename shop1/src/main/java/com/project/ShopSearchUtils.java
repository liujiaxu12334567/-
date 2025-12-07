package com.project;

public class ShopSearchUtils {

    public static int fibonacciSearch(ShopItem[] arr, int n, int targetId) {
        System.out.println("\n========== 斐波那契查找 (Fibonacci Search) ==========");
        System.out.println("设计思路：利用斐波那契数列进行分割查找");
        System.out.println("[斐波那契查找] 比较过程：");
        System.out.println("查找目标 ID: " + targetId + "\n");

        int[] fib = new int[50];
        fib[0] = 0;
        fib[1] = 1;
        for (int i = 2; i < 50; i++) {
            fib[i] = fib[i - 1] + fib[i - 2];
        }

        int k = 0;
        while (fib[k] < n) k++;

        ShopItem[] temp = new ShopItem[fib[k]];
        for (int i = 0; i < n; i++) {
            temp[i] = arr[i];
        }
        for (int i = n; i < fib[k]; i++) {
            temp[i] = arr[n - 1];
        }

        int low = 0, high = n - 1, step = 0;

        while (low <= high) {
            int mid = low + fib[k - 1] - 1;
            if (mid >= n) mid = n - 1;

            int val = temp[mid].getItemId();
            step++;
            System.out.printf("步骤%d: 比较 目标(%d) 与 位置(%d)元素(%d) -> ", step, targetId, mid, val);

            if (val == targetId && mid < n) {
                System.out.println("相等，查找成功");
                System.out.println("✓ 找到元素：" + arr[mid]);
                System.out.println("====================================================\n");
                return mid;
            } else if (val < targetId) {
                System.out.println("目标更大，右移区间");
                low = mid + 1;
                k -= 2;
            } else {
                System.out.println("目标更小，左移区间");
                high = mid - 1;
                k -= 1;
            }

            if (k < 1) break;
        }

        System.out.println("\n✗ 未找到，查找失败！ID " + targetId + " 不存在");
        System.out.println("====================================================\n");
        return -1;
    }
}
