package Method_Study;

import java.util.Random;

public class Method_2 {

        public static void main(String[] args) {
//        需求:获取10个1-100之间的随机数并存入到数组当中,
//        要求保证数据是唯一的
            int arr [] = new int[10];
            Random R = new Random();

            for (int i = 0; i < arr.length;) {
                int rand = R.nextInt(100)+ 1;
                boolean flog = contis(rand,arr);
                if (flog == false){
                    arr[i] = rand;
                    i++;
                }
            }
            for (int i = 0; i < arr.length; i++) {
                System.out.print(arr[i] + " ");
            }
        }
    //定义一个方法，判断num在数组arr中是否存在
    public static boolean contis(int num,int arr []){
        for (int i = 0; i < arr.length; i++) {
            if (num == arr[i]){
                return true;
            }
        }
        return false;
    }
}
