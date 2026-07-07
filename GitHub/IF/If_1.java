package IF;
import java.util.Scanner;
public class If_1 {

    public static void main(String[] args) {
        //作业
        /*超市购物结账时，需要判断商品总价是否满足优惠条件:
        输入一个商品总价(整数)，如果总价≥100元，输出“可参与满减优惠”，否则输出“不满足优惠条件”。
        要求使用if-else选择结构实现。 */
        Scanner zj = new Scanner(System.in);
        System.out.println("if-else作业");
        System.out.println("输入商品总价：");

        int c = zj.nextInt();
        if (c >= 100) {
            System.out.println("可参与满减优惠");
        }
        else{
            System.out.println("不满足优惠条件");
        }
        zj.close();







    }
}  
