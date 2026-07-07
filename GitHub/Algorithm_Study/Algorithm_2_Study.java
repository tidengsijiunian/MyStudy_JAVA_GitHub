package Algorithm_Study;

import java.util.Random;
import java.util.Scanner;

public class Algorithm_2_Study {
    public static void main(String[] args) {
//        红包问题
//        给你两个整数M和N，M表示红包的总额，
//        N表示红包的个数现在又N个人来抽红包，
//        每个人都是随机的，打印每个人领的红包金额
//        注1:每个人最少1分钱
//        注2:每个人领完红包之后，至少预留1*N分钱
//        注3:最后一个人是拿剩余的总额
        int [] redenvelope = new int[2];
        redenvelope = input();
        allocation(redenvelope);
    }
    public static int [] input(){
        Scanner scanner = new Scanner(System.in);
        int amount_m = 0;
        int num_n;
        while (true){
            System.out.println("你要发多少钱的红包：");
            amount_m = scanner.nextInt();
            System.out.println("群里有几个人：");
            num_n = scanner.nextInt();
            if (amount_m > num_n){
                break;
            }else {
                System.out.println("你怎么能这么抠，那钱都比人少了怎么分,给我重新发！");
            }
        }
        int arr [] = new int[2];
        arr [0] = amount_m;
        arr [1] = num_n;
        return arr;
    }
    public static void allocation(int [] arr){
        Random random = new Random();
        int price_m = arr[0];
        int people_n = arr[1];
        for (int i = 0; i < people_n - 1; i++) {
            int remainingPeople = people_n - i;
            int max = price_m / remainingPeople * 2;  // 上限：人均的2倍
            int ran = random.nextInt((max - 1)) + 1;
            price_m -= ran;
            System.out.println("第" + (i + 1) + "个人抢到了" + ran);
        }
        System.out.println("第" + people_n + "个人抢到了" + price_m);
        return;
    }
}
