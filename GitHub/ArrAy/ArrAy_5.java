package ArrAy;
import java.util.Scanner;
public class ArrAy_5 {
    public static void main(String[] args) {
//        已知数组：{33, 5, 22, 44, 55, 33, 44, 22} （注意这里有重复！）
//        键盘录入任意一个数据，查找这个数据在数组中第1次出现的位置。
//        并且查找这个数据在数组中第2次出现的位置。
//        如果存在，打印对应的索引；
//        如果不存在，提示："第1次不存在" 或 "第2次不存在"。
//        进阶要求： 数组里有重复值，你要找到 第1次 和 第2次 的位置并打印出来。
        int arr[] = {33, 5, 22, 44, 55, 33, 44, 22};
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个数据：");
        int num = sc.nextInt();
        int one = -1;
        int two = -1;
        for (int i = 0; i < arr.length; i++) {
            if (num == arr[i]) {
                if (one == -1) {
                    one = i;
                } else if (two == -1) {
                    two = i;
                    break;
                }
            }
        }
        /*
        System.out.print("第一次出现的索引位置：" + one + ",");
        if (two != -1) {
            System.out.println("第二次出现的索引位置：" + two);
        }
        if (one == -1) {
            System.out.println("该数据不存在");
        }else if (two == -1 && one != -1){
            System.out.println("第2次不存在");
        }
        */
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
