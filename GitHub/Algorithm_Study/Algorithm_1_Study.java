package Algorithm_Study;

public class Algorithm_1_Study {
    public static void main(String[] args) {
//        移除元素
//        给你一个数组nums和一个值val，你需要删除所有数值等于val的元素
//        举例1:
//        输入:nums=[3,2,2,3] val=3输出:nums=[2,2]剩余2个元素
//        举例2:
//        输入: nums = [0,1,2,2,3,0,4,2] val = 2
//        输出:nums=[0,1,4,0,3]剩余5个元素
        int arr [] = {0,1,2,2,3,0,4,2};          // 原始数组
        System.out.println("请输入一个元素：");
        int val = 2;                                // 要移除的目标值
        int solw = 0;                               // 慢指针：指向下一个合格元素应该放的位置
        int fast = 0;                               // 快指针：扫描数组中的每一个元素
        while (fast < arr.length){                  // 快指针还没扫完数组
            if (arr[fast] == val){                  // 当前元素等于目标值 → 需要移除
                fast++;                             // 快指针跳过，慢指针不动（这个位置会被后续元素覆盖）
            }else {                                 // 当前元素不等于目标值 → 需要保留
                arr[solw] = arr[fast];              // 把合格元素搬到慢指针的位置
                solw++;                             // 慢指针后移，准备接收下一个合格元素
                fast++;                             // 快指针后移，继续扫描
            }
        }
        for (int i = 0; i < solw; i++) {            // solw 的值就是合格元素的数量
            System.out.println(arr[i]);             // 只输出前 solw 个元素
        }
    }
}