package review;
import java.util.Scanner;
public class Review {
    public static void main(String[] args) {
        String[][] provcity = {
                {"浙江", "杭州"},
                {"黑龙江", "哈尔滨"},
                {"广东", "广州"},
                {"福建", "厦门"},
                {"四川", "成都"},
        };
        for (String[] cache : provcity) {
            for (String address : cache) {
                System.out.println(address + " ");



            }
            System.out.println();
            //增强for循环实现输出省市
        }
        String[] name = {"刘","思","琪","大","坏","蛋"};
            for(String output : name){
        System.out.println(output);
    }
        System.out.println();

        //增强for循环实现输出数组元素
        String [] arr = {"今","天","天","气","很","好","很","愉快"};
            for(int x = 0;x < arr.length;x++){
                System.out.println("第" + (x+1) + "次循环，输出：" + arr[x] );
            }
        System.out.println();


            //输入字符串，利用增强for输出每个字符
            Scanner sc = new Scanner(System.in);
                System.out.println("请输入一个字符串：");
                String cache1 = sc.nextLine();
                String[] liu = cache1.split("");
                for(String cache2 : liu){
                    System.out.println(cache2);
                }
        System.out.println();


    }
}
