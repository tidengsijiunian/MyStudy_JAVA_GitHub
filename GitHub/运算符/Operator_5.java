package 运算符;
import java.util.Scanner;
public class Operator_5 {
    public static void main(String[] args) {
        //逻辑运算符
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        if (a % 2 == 1 && b  % 2 == 0) {
            System.out.println("a是奇数，b是偶数");
        }
        //键盘输入一个数判断他是否不在10之内
            if(a < 1 ||  a > 10) {
                System.out.println(a + "不在10之内");
            }else{
                System.out.println(a + "在10之内");
            }
        }
    }