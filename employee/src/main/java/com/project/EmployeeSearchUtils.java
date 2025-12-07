package com.project;

public class EmployeeSearchUtils {
    // 插值查找
    public static int interpolationSearchByEmployeeId(Employee[] arr, int keyEmployeeId) {
        System.out.println("[插值查找] 比较过程：");
        int left = 0;
        int right = arr.length - 1;
        int step = 0;

        while (left <= right && keyEmployeeId >= arr[left].getEmployeeId() && keyEmployeeId <= arr[right].getEmployeeId()) {
            if (left == right) {
                if (arr[left].getEmployeeId() == keyEmployeeId) {
                    step++;
                    System.out.printf("步骤%d: 比较 目标(%d) 与 位置(%d)元素(%d) -> 相等，查找成功\n", step, keyEmployeeId, left, arr[left].getEmployeeId());
                    return left;
                } else {
                    step++;
                    System.out.printf("步骤%d: 比较 目标(%d) 与 位置(%d)元素(%d) -> 不相等，查找失败\n", step, keyEmployeeId, left, arr[left].getEmployeeId());
                    return -1;
                }
            }

            step++;
            // 计算插值位置
            int pos = left + ((keyEmployeeId - arr[left].getEmployeeId()) * (right - left)) / 
                      (arr[right].getEmployeeId() - arr[left].getEmployeeId());
            
            int val = arr[pos].getEmployeeId();
            System.out.printf("步骤%d: 比较 目标(%d) 与 位置(%d)元素(%d) -> ", step, keyEmployeeId, pos, val);

            if (keyEmployeeId == val) {
                System.out.println("相等，查找成功");
                return pos;
            } else if (keyEmployeeId < val) {
                System.out.println("目标更小，左移区间");
                right = pos - 1;
            } else {
                System.out.println("目标更大，右移区间");
                left = pos + 1;
            }
        }

        System.out.println("未找到，查找失败");
        return -1;
    }
}