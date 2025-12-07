package com.project;

/**
 * 查找工具类
 * 实现：斐波那契查找
 */
public class SearchUtil {

    /**
     * 斐波那契查找（需要先排序）
     */
    public static void fibonacciSearch(SeqList list, int targetId) {
        System.out.println("\n========== 斐波那契查找过程 ==========");
        System.out.println("查找目标ID: " + targetId);
        
        // 先排序
        System.out.println("\n先对数据进行排序...");
        bubbleSortForSearch(list);
        
        Cinema[] arr = list.toArray();
        int n = arr.length;
        
        // 生成斐波那契数列
        int[] fib = generateFibonacci(n);
        int k = 0;
        while (fib[k] < n) {
            k++;
        }
        
        // 扩展数组到斐波那契数
        Cinema[] temp = new Cinema[fib[k]];
        System.arraycopy(arr, 0, temp, 0, n);
        for (int i = n; i < fib[k]; i++) {
            temp[i] = arr[n - 1];
        }
        
        int low = 0;
        int high = n - 1;
        int comparisons = 0;
        
        System.out.println("\n开始斐波那契查找:");
        
        while (low <= high) {
            int mid = low + fib[k - 1] - 1;
            if (mid > high) {
                mid = high;
            }
            
            comparisons++;
            System.out.println("\n第 " + comparisons + " 次比较:");
            System.out.println("  比较对象: " + temp[mid]);
            System.out.println("  查找范围: [" + low + ", " + high + "], mid = " + mid);
            
            if (temp[mid].getCinemaId() == targetId) {
                System.out.println("\n✓ 查找成功！");
                System.out.println("找到目标: " + temp[mid]);
                System.out.println("总比较次数: " + comparisons);
                return;
            } else if (temp[mid].getCinemaId() < targetId) {
                System.out.println("  目标值较大，在右半部分");
                low = mid + 1;
                k -= 2;
            } else {
                System.out.println("  目标值较小，在左半部分");
                high = mid - 1;
                k -= 1;
            }
            
            if (k < 0) k = 0;
        }
        
        System.out.println("\n✗ 查找失败！");
        System.out.println("未找到ID为 " + targetId + " 的电影院");
        System.out.println("总比较次数: " + comparisons);
    }

    /**
     * 生成斐波那契数列
     */
    private static int[] generateFibonacci(int n) {
        int[] fib = new int[50];
        fib[0] = 0;
        fib[1] = 1;
        for (int i = 2; i < 50; i++) {
            fib[i] = fib[i - 1] + fib[i - 2];
            if (fib[i] > n * 2) break;
        }
        return fib;
    }

    /**
     * 简单冒泡排序（用于查找前的排序）
     */
    private static void bubbleSortForSearch(SeqList list) {
        int n = list.size();
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (list.get(j).getCinemaId() > list.get(j + 1).getCinemaId()) {
                    Cinema temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                }
            }
        }
        System.out.println("排序完成！\n");
    }
}
