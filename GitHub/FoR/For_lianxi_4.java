package FoR;
import java.util.Scanner;
public class For_lianxi_4 {
    public static void main(String[] args) {
//        需求:键盘录入两个数字，表示一个范围。
//        统计这个范围中。
//        既能被6整除，又能被8整除数字有多少个?
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入第一个数字");
        int n = sc.nextInt();
        System.out.println("请输入第二个数字");
        int m = sc.nextInt();
        int count = 0;
        for(int i = n;i <= m;i++){
            if(i % 6 == 0 && i % 8 == 0){
                count++;
            }
        }
        System.out.println(count);
    }
}
