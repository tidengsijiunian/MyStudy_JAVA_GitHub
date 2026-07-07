package ArrAy;
import java.util.Scanner;
public class ArrAy_4 {
    public static void main(String[] args) {
//        需求：
//        已知数组元素为 {33, 5, 22, 44, 55, 337}
//        键盘录入任意一个数据，查找这个数据在数组中是否存在。
//
//        如果存在，打印第一次出现的索引
//
//        如果不存在，提示："该数据不存在"
            int arr [] = {33, 5, 22, 44, 55, 337};
            Scanner sc = new Scanner(System.in);
            //int count = 0;
            boolean count = false;
            System.out.println("请输入数据：");
            int num = sc.nextInt();
        for (int i = 0; i < arr.length; i++) {
                if (num == arr[i]){
                    count = true;
                    System.out.println("索引值为："+ i + "\t" + "数据为：" + arr[i]);
                    break;
                }
                }
            if (! count){
                System.out.println("该数据不存在");
        }
    }
}
