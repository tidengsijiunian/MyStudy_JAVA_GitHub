package switch选择;
import java.util.Scanner;
public class SwiTch_2 {
    public static void main(String[] args) {
//        需求:键盘录入星期数，显示今天的减肥活动。
//        周一:跑步
//        周二:游泳
//        周三:慢走
//        周四:动感单车
//        周五:拳击
//        周六:爬山
//        周日:好好吃一顿
        System.out.println("请输入今天是星期几:");
        Scanner sc = new Scanner(System.in);
        int week = sc.nextInt();
        switch(week){
            case 1:
                System.out.println("今天是跑步");
                break;
                case 2:
                    System.out.println("今天是游泳");
                    break;
                    case 3:
                        System.out.println("今天是慢走");
                        break;
                        case 4:
                            System.out.println("今天是动感单车");
                            break;
        case 5:
            System.out.println("今天是拳击");
            break;
            case 6:
                System.out.println("今天是爬山");
                break;
                case 7:
                    System.out.println("今天是好好吃一顿");
                    break;
                    default:
                        System.out.println("输入错误");
                        break;
        }
    }
}
