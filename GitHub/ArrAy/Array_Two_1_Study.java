package ArrAy;

public class Array_Two_1_Study {
    public static void main(String[] args) {
        //    定义一个二维数组：
//    int[][] arr = {
//            {1, 2, 3},
//            {4, 5, 6},
//            {7, 8, 9}
//    };
//    用嵌套循环打印出所有元素，输出格式为：
//            1 2 3
//            4 5 6
//            7 8 9
        int [] [] arr ={
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        for (int i = 0; i < arr.length; i++) {
            int arr2[] = arr[i];
            for (int i1 = 0; i1 < arr2.length; i1++) {
                System.out.print(arr2[i1] + " ");
            }
            System.out.println();
        }
    }
}
