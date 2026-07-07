package ArrAy;

public class ArrAy_9 {
    public static void main(String[] args) {
//        给定义一个递增有序数组，去除其中重复元素
        int arr[] = {1, 1, 2, 2, 2, 2, 3, 3, 3, 3};
        int slow = 0;//慢指针
        int fast = 1;//快指针
        //2.利用循环不断的移动快慢指针，找不重复的元素
        while (fast < arr.length){
            if (arr[slow] != arr[fast]){
                slow++;
                arr[slow] = arr[fast];
                }
                fast++;
            }
            for (int i = 0; i <= slow; i++) {
                System.out.println(arr[i]);
        }
    }
}
