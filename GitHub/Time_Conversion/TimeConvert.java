package Time_Conversion;
import java.util.Scanner;
public class TimeConvert {
    public static void main(String[] args) {
        /*时间转换
        校招时部分企业笔试将禁止编程题跳出页面，为提前适应，练习时请使用在线自测，而非本地DE。
    描述
    给定秒数seconds，将其转换为对应的小时数、分钟数和秒数，使得总时间不变，但分钟数和秒数都不超过59.
    输入描述:
    在一行中输入一个整数seconds，表示要转换的秒数，满足(0≤seconds≤10)。
    输出描述:
    一行，包含三个整数，依次为输入整数对应的小时数、分钟数和秒数(可能为零)，中间用一个空格隔开。
    示例1
    输入:3661
    输出:111
    说明:
    将 3661秒转换:3661÷3600=1 小时，余61 秒:61÷60=1分钟，余1 秒，结
    果为111。*/

        //自定义测试seconds

        Scanner sc = new Scanner(System.in);
        System.out.println("请输入要转换的秒数：");
        int seconds = sc.nextInt();


        //定义变量记录秒
        //题目要求seconds固定数值3661
        //int seconds = 3661;

        //获得seconds的小时时间
        int hour = seconds/3600;
        //3661 / 3600 = 1...61   一小时余61秒

        System.out.println("seconds转换后为：");
        int min = seconds % 3600 / 60;
        //3661 % 3600 = 61秒 / 60 = 1分钟1秒

        int sec = seconds % 3600 % 60;
        //3661 % 3600 = 61秒 % 60 = 1秒
        System.out.println(hour + "小时" + min + "分钟" + sec + "秒");
    }
}
