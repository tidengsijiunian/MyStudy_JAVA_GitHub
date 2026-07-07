package Method_Study;

import java.util.Scanner;

public class Method_8_Study {
    public static void main(String[] args) {
//        作业3:计算快递邮费
//        某快递公司的运费规则如下(首重1kg，超出部分按kg计算，不足1kg按1kg算):
//        首重1kg:10元;
//        超出1-5kg:每kg加2元;
//        超出5kg以上:每kg加1.5元。
//        键盘录入小数，表示用户快递的重量，计算最终的结果
//        要求1:快递重量必须大于0，否则重新输入
//        要求2:不同价位的计算，单独定义一个方法
        double dou = 0;
        double price = 0;
        dou = Weight();
        price = Prince(dou);
        System.out.println("最终运费为：" + price);
    }
    public static double Weight(){
//        键盘录入小数，表示用户快递的重量，计算最终的结果
//        要求1:快递重量必须大于0，否则重新输入
        double in = 0;
        Scanner scanner = new Scanner(System.in);
        System.out.println("请输入快递的重量(小数):");
        while (true){
            in = scanner.nextDouble();
            if (in >= 0){
                break;
            }
        }
        return in;
    }
    public static double Prince(double d){
        double kg =Math.ceil(d);
        double Pricerange = 10;
        if (kg > 1 && kg < 5){
            Pricerange+= kg * 2;
        } else if (kg > 5) {
            Pricerange+= 5 * 2;
            Pricerange+= (kg - 5) * 1.5;
        }
        return Pricerange;
    }
}
