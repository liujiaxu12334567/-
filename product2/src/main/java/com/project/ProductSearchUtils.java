package com.project;

public class ProductSearchUtils {
    // 斐波那契查找
    public static int fibonacciSearchByProductId(Product[] arr, int keyProductId) {
        System.out.println("[斐波那契查找] 比较过程：");
        int n = arr.length;
        int step = 0;
        
        // 构建斐波那契数列
        int[] fib = buildFibonacci(n);
        int k = 0;
        while (fib[k] < n) {
            k++;
        }
        
        // 扩展数组到F(k)长度，用最后一个元素填充
        Product[] temp = new Product[fib[k]];
        for (int i = 0; i < n; i++) {
            temp[i] = arr[i];
        }
        for (int i = n; i < fib[k]; i++) {
            temp[i] = arr[n - 1];
        }
        
        int low = 0;
        int high = n - 1;
        
        while (low <= high) {
            step++;
            int mid = low + fib[k - 1] - 1;
            int midValue;
            if (mid < n) {
                midValue = temp[mid].getProductId();
            } else {
                midValue = temp[n - 1].getProductId();
            }
            
            System.out.printf("步骤%d: 比较 目标(%d) 与 位置(%d)元素(%d) -> ", step, keyProductId, Math.min(mid, n - 1), midValue);
            
            if (keyProductId == midValue) {
                System.out.println("相等，查找成功");
                return Math.min(mid, n - 1);
            } else if (keyProductId < midValue) {
                System.out.println("目标更小，左移区间");
                high = mid - 1;
                k--;
            } else {
                System.out.println("目标更大，右移区间");
                low = mid + 1;
                k -= 2;
            }
        }
        
        System.out.println("未找到，查找失败");
        return -1;
    }
    
    // 构建斐波那契数列
    private static int[] buildFibonacci(int n) {
        int[] fib = new int[30]; // 足够大的数组
        fib[0] = 1;
        fib[1] = 1;
        for (int i = 2; i < fib.length; i++) {
            fib[i] = fib[i - 1] + fib[i - 2];
            if (fib[i] > n * 2) {
                break;
            }
        }
        return fib;
    }
}