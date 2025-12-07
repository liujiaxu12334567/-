package com.project;

public class SongSearchUtils {
    public static int fibonacciSearchById(Song[] arr, int keyId) {
        System.out.println("[斐波那契查找] 比较过程：");
        int n = arr.length;

        int fibMMm2 = 0;   // F(k-2)
        int fibMMm1 = 1;   // F(k-1)
        int fibM = fibMMm2 + fibMMm1; // F(k)
        while (fibM < n) {
            fibMMm2 = fibMMm1;
            fibMMm1 = fibM;
            fibM = fibMMm2 + fibMMm1;
        }

        int offset = -1;
        int step = 0;
        while (fibM > 1) {
            int i = Math.min(offset + fibMMm2, n - 1);
            int val = arr[i].getId();
            step++;
            System.out.printf("步骤%d: 比较 目标(%d) 与 位置(%d)元素(%d) -> ", step, keyId, i, val);
            if (keyId > val) {
                System.out.println("目标更大，右移区间");
                offset = i;
                fibM = fibMMm1;
                fibMMm1 = fibMMm2;
                fibMMm2 = fibM - fibMMm1;
            } else if (keyId < val) {
                System.out.println("目标更小，左移区间");
                fibM = fibMMm2;
                fibMMm1 = fibMMm1 - fibMMm2;
                fibMMm2 = fibM - fibMMm1;
            } else {
                System.out.println("相等，查找成功");
                return i;
            }
        }

        if (fibMMm1 == 1 && offset + 1 < n) {
            step++;
            int val = arr[offset + 1].getId();
            System.out.printf("步骤%d: 比较 目标(%d) 与 位置(%d)元素(%d) -> ", step, keyId, offset + 1, val);
            if (val == keyId) {
                System.out.println("相等，查找成功");
                return offset + 1;
            } else {
                System.out.println("不相等");
            }
        }

        System.out.println("未找到，查找失败");
        return -1;
    }
}
