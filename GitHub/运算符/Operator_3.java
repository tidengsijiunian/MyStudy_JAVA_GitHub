package 运算符;
import java.util.Scanner;
public class Operator_3 {
    public static void main(String[] args) {
        //关系运算符
        Scanner sc = new Scanner(System.in);
        //键盘录入你和你好朋友的身高，比一比谁更高
        System.out.println("请输入你的身高(单位：cm)");
        int a = sc.nextInt();
        System.out.println("请输入你好朋友的身高(单位：cm)");
        int b = sc.nextInt();
        sc.nextLine();
        System.out.println("请输入你的姓名");
        String yourname = sc.nextLine();
        System.out.println("请输入你好朋友的姓名");
        String firendname = sc.nextLine();
        if(a>b){
            System.out.println(yourname + "比" + firendname + "高");
        }else if(a<b){
            System.out.println(firendname + "比" + yourname + "高");
            sc.close();
        }
    }
}
