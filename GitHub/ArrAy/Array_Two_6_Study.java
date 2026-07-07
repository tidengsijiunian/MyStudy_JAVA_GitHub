package ArrAy;

public class Array_Two_6_Study {
    public static void main(String[] args) {
//        给定一个二维数组，找出最大值及其所在的行和列。
//        最大值：11，位置：(1,0)
        int[][] arr = {
                {2, 5, 9},
                {11, 3, 8},
                {4, 7, 6}
        };
        int max = 0;
        int line = 0;
        int train = 0;
        for (int i = 0; i < arr.length; i++) {
            int arr2 [] = arr[i];
            for (int i1 = 0; i1 < arr2.length; i1++) {
                if (max < arr2[i1]){
                    max = arr2[i1];
                    line = i;
                    train = i1;
                }
            }
        }
        System.out.println("最大值：" +  max + "(" + line + "," + train + ")");
    }
}