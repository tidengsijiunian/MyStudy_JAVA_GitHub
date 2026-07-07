package IF;

import java.util.Scanner;

public class If_3 {
    public static void main(String[] args) {
        //嵌套if
        //如果总价≥100元，输出“可参与满减优惠”，如果总价>=200，则打9折，否则输出“不满足优惠条件”
        System.out.println("请输入商品总价：");
        Scanner a = new Scanner(System.in);
        int i = a.nextInt();
        if(i>=100){
            System.out.println("可参与满减优惠");
            if(i>=200){
                System.out.println("达到200，可以打九折,打折后价格：");
                System.out.print(i * 0.9);
            }
        }
        else {
            System.out.println("不满足优惠条件");
        }
        a.close();
    }
}
