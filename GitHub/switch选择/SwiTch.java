package switch选择;
import java.util.Scanner;
public class SwiTch {
    public static void main(String[] args) {
        System.out.println("今天是星期几：");
        Scanner sc = new Scanner(System.in);
        String weekday = sc.nextLine();
        //接收的变量weekday是字符串类型
        switch (weekday) {
        //switch 特性：匹配 case 后不加 break 会触发穿透，依次执行后续所有 case 代码
            case "1":
                System.out.println("来坐牢了"); 
                break;
            case "2":
                System.out.println("生无可念");
                break;
            case "3":
                System.out.println("我要回家"); 
                break;
            case "4":
                System.out.println("后天就要放假了"); 
                break;
            case "5":
                System.out.println("明天放假了"); 
                break;
            case "6":
                System.out.println("minecraft启动！");
                break; 
            case "7":
                System.out.println("minecraft！"); 
                System.out.println("明天又要去学校了，抓紧玩");
                break;
            case "一":
                System.out.println("来坐牢了"); 
                break;
            case "二":
                System.out.println("生无可念");
                break;
            case "三":
                System.out.println("我要回家"); 
                break;
            case "四":
                System.out.println("后天就要放假了"); 
                break;
            case "五":
                System.out.println("明天放假了"); 
                break;
            case "六":
                System.out.println("minecraft启动！");
                break; 
            case "七":
                System.out.println("minecraft！"); 
                System.out.println("明天又要去学校了，抓紧玩");
                break;
            case "天":
                System.out.println("minecraft！"); 
                System.out.println("明天又要去学校了，抓紧玩");
                break;
            default:
                break;
        }
        sc.close();
    }
}
