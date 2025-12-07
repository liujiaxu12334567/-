package com.project;

public class GameSearchUtils {

    public static int interpolationSearch(Game[] arr, int n, int targetId) {
        System.out.println("\n========== 插值查找 (Interpolation Search) ==========");
        System.out.println("设计思路：根据目标值在范围内的比例估算位置");
        System.out.println("[插值查找] 比较过程：");
        System.out.println("查找目标 ID: " + targetId + "\n");
        
        int left = 0, right = n - 1, step = 0;
        
        if (targetId < arr[left].getGameId()) {
            step++;
            System.out.printf("步骤%d: 比较 目标(%d) 与 最小值(%d) -> ", step, targetId, arr[left].getGameId());
            System.out.println("目标小于最小值，查找失败");
            System.out.println("\n✗ 未找到，查找失败！ID " + targetId + " 不存在");
            System.out.println("====================================================\n");
            return -1;
        }
        
        if (targetId > arr[right].getGameId()) {
            step++;
            System.out.printf("步骤%d: 比较 目标(%d) 与 最大值(%d) -> ", step, targetId, arr[right].getGameId());
            System.out.println("目标大于最大值，查找失败");
            System.out.println("\n✗ 未找到，查找失败！ID " + targetId + " 不存在");
            System.out.println("====================================================\n");
            return -1;
        }
        
        while (left <= right && targetId >= arr[left].getGameId() && targetId <= arr[right].getGameId()) {
            if (left == right) {
                step++;
                int val = arr[left].getGameId();
                System.out.printf("步骤%d: 比较 目标(%d) 与 位置(%d)元素(%d) -> ", step, targetId, left, val);
                if (val == targetId) {
                    System.out.println("相等，查找成功");
                    System.out.println("✓ 找到元素：" + arr[left]);
                    System.out.println("====================================================\n");
                    return left;
                } else {
                    System.out.println("不相等");
                }
                break;
            }
            
            int pos = left + (int)(((double)(targetId - arr[left].getGameId()) / 
                                    (arr[right].getGameId() - arr[left].getGameId())) * (right - left));
            
            int val = arr[pos].getGameId();
            step++;
            System.out.printf("步骤%d: 比较 目标(%d) 与 位置(%d)元素(%d) -> ", step, targetId, pos, val);
            
            if (val == targetId) {
                System.out.println("相等，查找成功");
                System.out.println("✓ 找到元素：" + arr[pos]);
                System.out.println("====================================================\n");
                return pos;
            } else if (val < targetId) {
                System.out.println("目标更大，搜索右半部分");
                left = pos + 1;
            } else {
                System.out.println("目标更小，搜索左半部分");
                right = pos - 1;
            }
        }
        
        // 在范围内但未找到目标值
        System.out.println("已搜索完所有可能位置，目标值在范围内但不存在于数组中");
        System.out.println("\n✗ 未找到，查找失败！ID " + targetId + " 不存在");
        System.out.println("====================================================\n");
        return -1;
    }
}
