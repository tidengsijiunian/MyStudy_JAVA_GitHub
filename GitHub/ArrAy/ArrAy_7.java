package ArrAy;

import java.util.Random;

public class ArrAy_7 {
    public static void main(String[] args) {
//        需求:已知数组元素为{1,2,3,4,5,6,7,8,9,10}
//        要求:打乱数组中的数据
        int arr[] = {1,2,3,4,5,6,7,8,9,10};
        Random random = new Random();
        int temp = 0;
        for (int i = 0; i < arr.length; i++) {
            int n = random.nextInt(i + 1);
            temp = arr[i];
            arr[i] = arr[n];
            arr[n] = temp;
        }
        for (int i = 0;i < arr.length;i++) {
            System.out.println(arr[i]);
        }

    }
}
