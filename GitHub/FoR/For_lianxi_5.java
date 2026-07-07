package FoR;

public class For_lianxi_5 {
    public static void main(String[] args) {
//        有一组特殊的数字，
//        从第三项开始，
//        每一项都是前两项的数字和，
//        请问第10项的数字是多少?
//        0, 1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89...
        int sum = 0;
        int sum1 = 1;
        int sum2 = 0;
        for(int i = 0;i <= 20 ;i++){
            sum = sum1 + sum2;
            sum1 = sum2;
            sum2 = sum;
            System.out.println(sum);
        }
    }
}
