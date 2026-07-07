package ArrAy;

import java.util.Scanner;

public class ArrAy_12_study {
    public static void main(String[] args) {
//        作业3:查找元素(力扣算法)
//        给定一个递增的有序数组和一个目标值，
//        在数组中找到目标值，打印其索引。
//        如果目标值不存在于数组中，打印应插入的位置
//        举例1:
//        数据:nums=[1,3,5,6];target=5
//        输出:2
//        举例2:
//        数据:nums=[1,3,5,6],target=2
//        输出:1
//        举例3:
//        数据:nums=[1,3,5,6],target=7
//        输出:4
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个数据：");
        int target = sc.nextInt();
        int nums [] ={1,3,5,6};
        boolean flog = false;
        boolean flogtwo = false;
        int a = 0;
        for (int i = 0; i < nums.length; i++) {
            if (target == nums[i]){
                flog = true;
                a = i;
            }
        }
        if (flog == true){
            System.out.println("索引为：" + a);
        }else {
            for (int i = 0; i < nums.length; i++) {
                if (target <= nums[i]){
                    flogtwo = true;
                    a = i;
                    System.out.println("不在数组中，排序后索引位置为：" + a);
                    break;
                }
            }
            if (flogtwo == false){
                System.out.println("不在数组中，排序后索引位置为：" + nums.length);
            }
        }
    }
}
