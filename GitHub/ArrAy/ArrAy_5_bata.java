package ArrAy;

import java.util.Scanner;

public class ArrAy_5_bata {
    public static void main(String[] args) {
        int arr[] = {33, 5, 22, 44, 55, 33, 44, 22};
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个数据：");
        int num = sc.nextInt();
        int one = -1;
        int two = -1;
        for (int i = 0; i < arr.length; i++) {
            if (num == arr[i]) {
                one = i;
                break;
            }
        }
        if(one!=-1){
            for(int i = one + 1; i< arr.length; i++){
                if(num==arr[i]){
                    two=i;
                    break;
                }
            }
        }
        if (one == -1) {
            System.out.println("该数据不存在");
        } else {
            System.out.println("第一次出现的索引位置：" + one);
            if (two != -1) {
                System.out.println("第二次出现的索引位置：" + two);
            } else {
                System.out.println("第2次不存在");
            }
        }
    }
}

