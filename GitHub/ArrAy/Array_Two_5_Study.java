package ArrAy;

public class Array_Two_5_Study {
    public static void main(String[] args) {
//        给定一个二维数组，计算每一行的和，并存入一个新的一维数组。
//        每行和：10, 26, 42
        int[][] arr = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12}
        };
        int sum = 0;
        int arr2 [] = new int[arr.length];
        for (int i = 0; i < arr.length; i++) {
            int arr3 [] = arr[i];
            sum = 0;
            for (int i1 = 0; i1 < arr3.length; i1++) {
                sum += arr3[i1];
            }
            arr2[i] = sum;
        }
        System.out.print("每行和：");
        for (int i = 0; i < arr2.length; i++) {
            System.out.print(arr2[i] + "\t");
        }
    }
}
