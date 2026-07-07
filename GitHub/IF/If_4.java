package IF;
import java.util.Scanner;
public class If_4 {
    public static void main(String[] args) {
        //作业
        /*通过键盘输入顾客每件商品的价格，然后根据顾客的消费来打折
        消费三百元以下不打折，
        超过三百元，但是不超过五百元，减五十元
        超过五百元，减100
         */
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        System.out.println("请输入商品价格");
        for(int i = 1;i <= 5;i++) {
            System.out.println("请输入第" + i + "件商品的价格");
            int price = sc.nextInt();
            sum += price;
        }
        if (sum <= 300){
            System.out.println("不打折");
        } else if (sum > 300 && sum < 500){
            System.out.println("减50元，降价后为：" + (sum - 50));
        }
        else {
            System.out.println("超过500元，减100元，降价后为：" + (sum - 100));
        }
        sc.close();
    }
}
