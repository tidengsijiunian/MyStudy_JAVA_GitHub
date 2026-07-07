package ArrAy;

import java.util.Random;

public class ArrAy_8 {

    public static void main(String[] args) {
//        需求:获取10个1-100之间的随机数并存入到数组当中,
//        要求保证数据是唯一的
        int arr [] = new int[10];
        Random R = new Random();

        for (int i = 0; i < arr.length;) {
            int rand = R.nextInt(100)+ 1;
            boolean flog = false;
            for (int j = 0;j < i;j++) {
                if (arr[j] == rand){
                    flog = true;
                    break;
                }
            }
            if (flog == false){
                arr[i] = rand;
                i++;
            }

        }
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}