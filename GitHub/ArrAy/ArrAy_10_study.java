package ArrAy;

public class ArrAy_10_study {
    public static void main(String[] args) {
//        作业1:两数之和(力扣算法)
//        给定一个整数数组nums和一个整数目标值target，
//        请你在该数组中找出和为目标值target 的那两个整数，并输出它们的数组索引。
//        提示:先不用考虑效率问题，两层循环即可完成
//        要求1:只要输出第一对满足要求的情况
//        要求2:输出所有满足要求的情况
        int nums [] = {2, 7, 11, 5, 15, 4};
        int target = 9;
        for (int i = 0; i < nums.length - 1; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target){
                    System.out.println("第一个索引：" + i +
                            ",第二个索引是:" + j);
                }
            }
        }
    }
}
