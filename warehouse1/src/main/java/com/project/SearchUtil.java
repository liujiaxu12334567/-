package com.project;

/**
 * 查找工具类
 * 实现：二分查找
 */
public class SearchUtil {

    /**
     * 二分查找（需要先排序）
     */
    public static void binarySearch(LinkedList list, int targetId) {
        System.out.println("\n========== 二分查找过程 ==========");
        System.out.println("查找目标ID: " + targetId);
        
        System.out.println("\n先对数据进行排序...");
        insertionSortForSearch(list);
        
        Warehouse[] arr = list.toArray();
        int left = 0;
        int right = arr.length - 1;
        int comparisons = 0;
        
        System.out.println("\n开始二分查找:");
        
        while (left <= right) {
            int mid = left + (right - left) / 2;
            comparisons++;
            
            System.out.println("\n第 " + comparisons + " 次比较:");
            System.out.println("  比较对象: " + arr[mid]);
            System.out.println("  查找范围: [" + left + ", " + right + "], mid = " + mid);
            
            if (arr[mid].getWarehouseId() == targetId) {
                System.out.println("\n✓ 查找成功！");
                System.out.println("找到目标: " + arr[mid]);
                System.out.println("总比较次数: " + comparisons);
                return;
            } else if (arr[mid].getWarehouseId() < targetId) {
                System.out.println("  目标值较大，在右半部分");
                left = mid + 1;
            } else {
                System.out.println("  目标值较小，在左半部分");
                right = mid - 1;
            }
        }
        
        System.out.println("\n✗ 查找失败！");
        System.out.println("未找到ID为 " + targetId + " 的仓库");
        System.out.println("总比较次数: " + comparisons);
    }

    private static void insertionSortForSearch(LinkedList list) {
        Warehouse[] arr = list.toArray();
        int n = arr.length;
        
        for (int i = 1; i < n; i++) {
            Warehouse key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j].getWarehouseId() > key.getWarehouseId()) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
        
        list.fromArray(arr);
        System.out.println("排序完成！\n");
    }
}
