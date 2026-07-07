package ArrAy;

public class Array_Two_3_Study {
    public static void main(String[] args) {
//           用增强for循环遍历同一个数组，打印每个元素。
        int arr [] [] ={
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };
        for (int [] arr2 : arr){
            for (int i = 0; i < arr2.length; i++) {
                System.out.print(arr2[i] + " ");
            }
            System.out.println();
        }
    }
}