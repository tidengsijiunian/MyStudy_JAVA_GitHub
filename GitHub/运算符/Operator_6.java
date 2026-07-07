package 运算符;

import java.util.Scanner;

public class Operator_6 {
    public static void main(String[] args) {
        //三元运算符
        //获取a或者b中较大的数
        //方式1：判断后直接赋值输出
        System.out.println("判断后直接赋值输出,请输入a和b的数值:");
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int max = a > b ? a :b ;
        System.out.println(max);

        //方式2：在打印中判断输出
        Scanner sc1 = new Scanner(System.in);
        int a1 = sc1.nextInt();
        int b1 = sc1.nextInt();
        System.out.println("打印中判断输出,请输入a1和b1的数值:");
        System.out.println(a1 > b1 ? a1 :b1);
    }
}
