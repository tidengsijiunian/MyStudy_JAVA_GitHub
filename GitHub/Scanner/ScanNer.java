package Scanner;
import java.util.Scanner;
public class ScanNer {
    public static void main(String[] args) {
        //测试scanner
        System.out.println("测试scanner");
        Scanner a = new Scanner(System.in);
        System.out.println("输入：");
        String b = a.nextLine();
        System.out.println("输出");
        System.out.print(b);
        a.close();
    }
    
}