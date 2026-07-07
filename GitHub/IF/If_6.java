package IF;
import java.util.Scanner;
public class If_6 {
    public static void main(String[] args) {
        //计算电费
// 用电量计算采取阶梯计费原则，规则如下:
//        [0~100]度，按0.5元/度计费1.
//        (100~200]度，按0.8元/度计费2.3.(超过200]度，按1.2元/度计费输入变量usage表示实际用电量，输出总电费cost。
//        示例输入:usage=150
//        示例输出:cost=100*0.5+50*0.8=90
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入用电量(度):");
        int usage = sc.nextInt();

        double cost = 0.0;
        if (usage < 0) {
            System.out.println("输入错误");
        } else if (usage <= 100) {
            cost = usage * 0.5;
        } else if (usage <= 200) {
            cost = 100 * 0.5 + (usage - 100) * 0.8;
        } else {
            cost = 100 * 0.5 + 100 * 0.8 + (usage - 200) * 1.2;
        }
        System.out.println("总电费为:" + cost);
    }
}


