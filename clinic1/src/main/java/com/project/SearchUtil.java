package com.project;

public class SearchUtil {

    // 插值查找
    public static int interpolationSearch(Appointment[] arr, int n, int targetId) {
        System.out.println("\n========== 插值查找 (Interpolation Search) ==========");
        System.out.println("设计思路：");
        System.out.println("1. 要求：数组必须已排序且分布相对均匀");
        System.out.println("2. 根据目标值在范围内的位置比例，估算目标可能的位置");
        System.out.println("3. 公式：pos = low + [(targetId - arr[low].id) * (high - low) / (arr[high].id - arr[low].id)]");
        System.out.println("4. 对于均匀分布的数据，平均复杂度 O(log log n)");
        System.out.println("5. 比二分查找更适合数据分布均匀的情况\n");

        System.out.println("查找目标 ID: " + targetId);
        System.out.println("数据范围: [" + arr[0].getAppointmentId() + ", " + arr[n-1].getAppointmentId() + "]\n");
        
        int left = 0;
        int right = n - 1;
        int step = 1;

        // 先检查目标是否在范围外
        if (targetId < arr[left].getAppointmentId()) {
            System.out.println("第 " + step + " 次比较:");
            System.out.println("  比较对象: " + arr[left]);
            System.out.println("  比较值: arr[0].id = " + arr[left].getAppointmentId());
            System.out.println("  结果: 目标值 " + targetId + " < 最小值 " + arr[left].getAppointmentId());
            System.out.println("✗ 查找失败！ID " + targetId + " 小于数组最小值");
            System.out.println("====================================================\n");
            return -1;
        }
        
        if (targetId > arr[right].getAppointmentId()) {
            System.out.println("第 " + step + " 次比较:");
            System.out.println("  比较对象: " + arr[right]);
            System.out.println("  比较值: arr[" + right + "].id = " + arr[right].getAppointmentId());
            System.out.println("  结果: 目标值 " + targetId + " > 最大值 " + arr[right].getAppointmentId());
            System.out.println("✗ 查找失败！ID " + targetId + " 大于数组最大值");
            System.out.println("====================================================\n");
            return -1;
        }

        while (left <= right) {
            if (left == right) {
                System.out.println("第 " + step + " 次比较:");
                System.out.println("  查找范围已缩小到单个元素: [" + left + "]");
                System.out.println("  比较对象: " + arr[left]);
                System.out.println("  比较值: arr[" + left + "].id = " + arr[left].getAppointmentId());
                if (arr[left].getAppointmentId() == targetId) {
                    System.out.println("  结果: 目标值 " + targetId + " == " + arr[left].getAppointmentId());
                    System.out.println("✓ 查找成功！在索引 " + left + " 处找到");
                    System.out.println("====================================================\n");
                    return left;
                } else {
                    System.out.println("  结果: 目标值 " + targetId + " ≠ " + arr[left].getAppointmentId());
                    System.out.println("✗ 查找失败！ID " + targetId + " 不存在");
                    System.out.println("====================================================\n");
                    return -1;
                }
            }

            // 计算插值位置
            System.out.println("第 " + step + " 次比较:");
            System.out.println("  当前查找范围: [" + left + ", " + right + "]");
            System.out.println("  范围边界值: arr[" + left + "].id = " + arr[left].getAppointmentId() + 
                             ", arr[" + right + "].id = " + arr[right].getAppointmentId());
            
            int pos = left + (int)(((double)(targetId - arr[left].getAppointmentId()) / 
                                    (arr[right].getAppointmentId() - arr[left].getAppointmentId())) * 
                                    (right - left));

            // 确保pos在有效范围内
            if (pos < left) pos = left;
            if (pos > right) pos = right;

            System.out.println("  插值计算: pos = " + left + " + [(" + targetId + " - " + arr[left].getAppointmentId() + 
                             ") / (" + arr[right].getAppointmentId() + " - " + arr[left].getAppointmentId() + 
                             ")] * (" + right + " - " + left + ") = " + pos);
            System.out.println("  比较对象: " + arr[pos]);
            System.out.println("  比较值: arr[" + pos + "].id = " + arr[pos].getAppointmentId());

            if (arr[pos].getAppointmentId() == targetId) {
                System.out.println("  结果: 目标值 " + targetId + " == " + arr[pos].getAppointmentId());
                System.out.println("✓ 查找成功！在索引 " + pos + " 处找到");
                System.out.println("====================================================\n");
                return pos;
            } else if (arr[pos].getAppointmentId() < targetId) {
                System.out.println("  结果: 目标值 " + targetId + " > " + arr[pos].getAppointmentId() + "，继续在右半部分查找");
                System.out.println("  新范围: [" + (pos + 1) + ", " + right + "]\n");
                left = pos + 1;
            } else {
                System.out.println("  结果: 目标值 " + targetId + " < " + arr[pos].getAppointmentId() + "，继续在左半部分查找");
                System.out.println("  新范围: [" + left + ", " + (pos - 1) + "]\n");
                right = pos - 1;
            }
            step++;
        }

        System.out.println("✗ 查找失败！ID " + targetId + " 不存在");
        System.out.println("====================================================\n");
        return -1;
    }
}
