package ArrAy;
import java.util.Scanner;
public class ArrAy_3 {
    public static void main(String[] args) {
//        需求:键盘录入5个的整数，存入数组当中，并进行遍历
        Scanner sc = new Scanner(System.in);
        int arr [] = new int[5];
        for (int n = 0; n < arr.length; n++) {
            System.out.println("请输入第" + (n+1) +"个数值");
            arr[n] = sc.nextInt();
        }
        System.out.println("遍历：");
        for (int t = 0; t < arr.length; t++) {
            System.out.println(arr[t]);
        }
    }
}
