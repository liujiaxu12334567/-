package com.project;

public class StudentSearchUtils {
    // 插值查找
    public static int interpolationSearchById(Student[] arr, int keyId) {
        System.out.println("[插值查找] 比较过程：");
        int left = 0;
        int right = arr.length - 1;
        int step = 0;

        while (left <= right && keyId >= arr[left].getStudentId() && keyId <= arr[right].getStudentId()) {
            if (left == right) {
                step++;
                int val = arr[left].getStudentId();
                System.out.printf("步骤%d: 比较 目标(%d) 与 位置(%d)元素(%d) -> ", step, keyId, left, val);
                if (val == keyId) {
                    System.out.println("相等，查找成功");
                    return left;
                } else {
                    System.out.println("不相等");
                    break;
                }
            }

            // 插值公式计算位置
            int pos = left + (int)(((double)(keyId - arr[left].getStudentId()) / 
                    (arr[right].getStudentId() - arr[left].getStudentId())) * (right - left));
            
            int val = arr[pos].getStudentId();
            step++;
            System.out.printf("步骤%d: 比较 目标(%d) 与 位置(%d)元素(%d) -> ", step, keyId, pos, val);

            if (keyId == val) {
                System.out.println("相等，查找成功");
                return pos;
            } else if (keyId < val) {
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
