package Continue;
import java.util.Scanner;
public class ContiNue_2 {
    public static void main(String[] args) {
//        牛牛在酒桌上玩一个小游戏，第一个人从1开始数数,
//        如果遇到数字中含有数字4或数字是4的倍数，则跳过这个数字报下一个，
//        谁数错了就要罚酒一杯。
//        请你帮助牛牛列出1到n之间所有既不包含数字4又不是4的倍数的整数，按升序输出。
//        输入描述:
//        在一行中输入一个正整数n，满足1≤n≤105。
//        输出描述:
//        按升序输出所有满足条件的整数，每个数字占一行。
//        示例1
//        输入:9
//        输出:1，2,3,4,5,6,7,8,9
//        说明:在1到9中，数字4含有数字4 且4,
//        8为4的倍数，应跳过，剩余数字按升序输出。
        int i = 0;
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("请输入1~105之间的数：");
            i = sc.nextInt();
            if (i <= 105 && i >= 1)
                break;
        }
        for (int n = 1; n <= i; n++) {
            if (n % 10 == 4 || n / 10 % 10 == 4 || n % 4 == 0) {
                System.out.println("今朝有酒，今朝醉");
                continue;
            }
            System.out.println(n);
        }
    }
}