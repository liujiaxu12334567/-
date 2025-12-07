package com.project;

public class AthleteSearchUtils {

    public static int interpolationSearch(Athlete[] arr, int n, int targetId) {
        System.out.println("\n========== 插值查找 (Interpolation Search) ==========");
        System.out.println("设计思路：根据目标值比例估算位置");
        System.out.println("[插值查找] 比较过程：");
        System.out.println("查找目标 ID: " + targetId + "\n");
        
        int left = 0, right = n - 1, step = 0;
        
        while (left <= right && targetId >= arr[left].getAthleteId() && targetId <= arr[right].getAthleteId()) {
            if (left == right) {
                step++;
                int val = arr[left].getAthleteId();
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
            
            int pos = left + (int)(((double)(targetId - arr[left].getAthleteId()) / 
                                    (arr[right].getAthleteId() - arr[left].getAthleteId())) * (right - left));
            
            int val = arr[pos].getAthleteId();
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
        
        System.out.println("\n✗ 未找到，查找失败！ID " + targetId + " 不存在");
        System.out.println("====================================================\n");
        return -1;
    }
}
