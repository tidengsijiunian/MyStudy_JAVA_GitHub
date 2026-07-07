package 提取每位数字;
import java.util.Scanner;
public class ExtractDigits {
    public static void main(String[] args) {
        System.out.println("请输入一串数字：");
        Scanner input = new Scanner(System.in);
        String num = input.nextLine();
        for(int i = 0;i < num.length();i++){
            System.out.println(num.charAt(i));
        }
    }
}
