package Break_Study;
import java.util.Scanner;
public class Break_2 {
    public static void main(String[] args) {
        //键盘录入一个大于等于2的整数
        //判断是否为质数
        Scanner sc = new Scanner(System.in);
        int i = 0;
        while (true) {
            System.out.println("请输入大于1的数：");
            i = sc.nextInt();
            if (i > 1)
                break;
        }
        int count = 0;
        for (int n = 2;n < i;n ++) {
            if (i % n == 0) {
                count++;
            }
        }
        if (count == 0)
            System.out.println(i + "是质数");
        else
            System.out.println(i + "不是质数");

    }
}
