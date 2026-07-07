package 运算符;
import java.util.Scanner;
public class Operator_4 {
    public static void main(String[] args) {
        //判断一个数值是否是奇数
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        if (a % 2 == 1) {
            System.out.println(a + "是奇数");
        } else {
            System.out.println(a + "是偶数");
        }
    }
}
