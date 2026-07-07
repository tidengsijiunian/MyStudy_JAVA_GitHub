package IF;
import java.util.Scanner;
public class If_8 {
    public static void main(String[] args) {
//        需求:很多App都有不同的优惠券假设，
//        现在有以下优惠券
//        全场商品满10减8
//        全场商品满50减30
//        全场商品满100减50
//        全场商品满200减90
//        会员卡:全场8折请问:会员卡和优惠券不能同时使用，最优惠的价格是多少?
        System.out.println("请输入商品价格");
        Scanner sc = new Scanner(System.in);
        double price = sc.nextDouble();
        Double vip = price * 0.8;
        double youhuiquan ;
        if (price >=200){
            youhuiquan = price -90;
        }else if (price >=100){
            youhuiquan = price -50;
        }else if (price >=50){
            youhuiquan = price -30;
        }else if (price >=10){
            youhuiquan = price -8;
        }else {
            youhuiquan = price;
        }
        if (youhuiquan < vip){
            System.out.println("最优惠的价格是"+youhuiquan+"应该使用优惠券");
        }else {
            System.out.println("最优惠的价格是"+vip+"应该使用会员卡");
        }
        sc.close();
        System.out.println("程序结束");
    }
}
