package ArrAy;

public class Array_Two_2_Study {
    public static void main(String[] args) {
//        求出所有元素的总和。
//      int[][] arr = {
//            {1, 2, 3},
//            {4, 5, 6},
//            {7, 8, 9}
//    };
//        输出：总和为：45
        int[][] arr = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
    };
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            int arr2 [] = arr[i];
            for (int i1 = 0; i1 < arr2.length; i1++) {
                sum+=arr2[i1];
            }
        }
        System.out.println("数组总和的数值为" + sum);
    }
}
