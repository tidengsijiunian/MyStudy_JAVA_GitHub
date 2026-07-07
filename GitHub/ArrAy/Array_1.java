package ArrAy;

public class Array_1 {
    public static void main(String[] args) {
        //数组里面每个数值都有一个对应的索引值，俗称下标，比如1对应的下标是0
        int arr [] = {1,2,3,4};
        //对应的下标：   0,1,2,3
        for (int i = 0;i < arr.length;i++)
            //i < arr.length可以理解为i < 4，
            // arr.length代表arr这个数组有多长存了几个数值
        System.out.println(arr[i]);
        //arr[i]就是告诉println打印arr的第几个下标
        //当arr[i = 0]的时候就是打印数组的下标0号，则输出：1
    }
}
