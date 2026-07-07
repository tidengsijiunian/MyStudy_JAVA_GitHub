package RandoM;
import java.util.Random;
import java.util.Scanner;
public class Random_1 {
    public static void main(String[] args) {
//        生成一个1~100之间的随机数，
//        利用键盘录入模拟猜的动作，一直猜，直到猜中为止
        int i = 0,n = 0;
        Random r = new Random();
        i = r.nextInt(100) + 1;
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个1~100的数：");
        while (true){
            n = sc.nextInt();
            if (n > i) {
                System.out.println("猜大了，再来");
            }
            else if (n < i) {
                System.out.println("猜小了，再来");
            }
            else if (n == i){
                System.out.println("你猜对了真聪明");
                break;
            }
        }

    }
}
