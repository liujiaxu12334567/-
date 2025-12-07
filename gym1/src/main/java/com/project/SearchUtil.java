package com.project;

public class SearchUtil {

    public static void interpolationSearch(SeqList list, int targetId) {
        System.out.println("\n========== 插值查找过程 ==========");
        System.out.println("查找目标ID: " + targetId);
        
        System.out.println("\n先对数据进行排序...");
        selectionSortForSearch(list);
        
        GymMember[] arr = list.toArray();
        int left = 0;
        int right = arr.length - 1;
        int comparisons = 0;
        
        System.out.println("\n开始插值查找:");
        
        while (left <= right && targetId >= arr[left].getMemberId() && targetId <= arr[right].getMemberId()) {
            if (left == right) {
                comparisons++;
                System.out.println("\n第 " + comparisons + " 次比较:");
                System.out.println("  比较对象: " + arr[left]);
                
                if (arr[left].getMemberId() == targetId) {
                    System.out.println("\n✓ 查找成功！");
                    System.out.println("找到目标: " + arr[left]);
                    System.out.println("总比较次数: " + comparisons);
                    return;
                }
                break;
            }
            
            int pos = left + ((targetId - arr[left].getMemberId()) * (right - left)) / 
                      (arr[right].getMemberId() - arr[left].getMemberId());
            
            if (pos < left) pos = left;
            if (pos > right) pos = right;
            
            comparisons++;
            System.out.println("\n第 " + comparisons + " 次比较:");
            System.out.println("  比较对象: " + arr[pos]);
            System.out.println("  查找范围: [" + left + ", " + right + "], pos = " + pos);
            
            if (arr[pos].getMemberId() == targetId) {
                System.out.println("\n✓ 查找成功！");
                System.out.println("找到目标: " + arr[pos]);
                System.out.println("总比较次数: " + comparisons);
                return;
            } else if (arr[pos].getMemberId() < targetId) {
                System.out.println("  目标值较大，在右半部分");
                left = pos + 1;
            } else {
                System.out.println("  目标值较小，在左半部分");
                right = pos - 1;
            }
        }
        
        System.out.println("\n✗ 查找失败！");
        System.out.println("未找到ID为 " + targetId + " 的会员");
        System.out.println("总比较次数: " + comparisons);
    }

    private static void selectionSortForSearch(SeqList list) {
        int n = list.size();
        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                if (list.get(j).getMemberId() < list.get(minIdx).getMemberId()) {
                    minIdx = j;
                }
            }
            if (minIdx != i) {
                GymMember temp = list.get(i);
                list.set(i, list.get(minIdx));
                list.set(minIdx, temp);
            }
        }
        System.out.println("排序完成！\n");
    }
}
