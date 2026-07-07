package ArrAy;

public class Array_Two_4_Study {
    public static void main(String[] args) {
//        给定一个二维数组，打印出所有偶数及其所在的行列位置。
//        8 在 (0,1)
//        12 在 (1,0)
//        4 在 (1,2)
//        6 在 (2,1)
//        2 在 (2,2)
        int[][] arr = {
                {3, 8, 5},
                {12, 7, 4},
                {9, 6, 2}
        };
        for (int n = 0;n < arr.length; n++ ){
            int [] arr2 = arr[n];
            for (int i = 0; i < arr2.length; i++) {
                if (arr2[i] % 2 == 0){
                    System.out.println(arr2[i] + "在" + "(" + n + "," + i + ")");
                }
            }
        }
    }
}
