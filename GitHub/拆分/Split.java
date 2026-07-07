package 拆分;
import java.util.Scanner;
public class Split {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int c = sc.nextInt();
        int num = c;
        int b = 1;
        for(int a = 0; a < String.valueOf(num).length(); a++){
            System.out.println(num / b % 10);
            b *= 10;
        }
    }
}
