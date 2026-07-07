package switch选择;

import java.util.Scanner;

public class SwiTch_3 {

    public static void main(String[] args) {
        // 需求:根据用户输入的月份，输出季节
        // 春季:3~5月
        // 夏季:6~8月
        // 秋季:9~11月
        // 冬季:12月、1月、2月

        // 提示用户输入月份
        System.out.println("请输入月份:");

        // 创建Scanner对象，用于接收用户输入
        Scanner sc = new Scanner(System.in);

        // 获取用户输入的月份
        int month = sc.nextInt();

        // 使用switch语句判断月份对应的季节
        switch(month){
            // 冬季：12月、1月、2月
            case 12:
            case 1:
            case 2:
                System.out.println("冬季");
                break; // 跳出switch语句，防止继续执行其他case

            // 春季：3月、4月、5月
            case 3:
            case 4:
            case 5:
                System.out.println("春季");
                break; // 跳出switch语句，防止继续执行其他case

            // 夏季：6月、7月、8月
            case 6:
            case 7:
            case 8:
                System.out.println("夏季");
                break; // 跳出switch语句，防止继续执行其他case

            // 秋季：9月、10月、11月
            case 9:
            case 10:
            case 11:
                System.out.println("秋季");
                break; // 跳出switch语句，防止继续执行其他case

            // 默认情况：输入的月份不在1-12范围内
            default:
                System.out.println("输入错误");
                break; // 跳出switch语句
        }
        sc.close();
    }
}