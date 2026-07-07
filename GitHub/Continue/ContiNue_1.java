package Continue;

public class ContiNue_1 {
    public static void main(String[] args) {
//        for (int i = 0; i < 10; i++) {
//            if (i == 3) {
//                continue;
//            }
//            System.out.println(i);
//        }

//        循环打印1~100之间的数字，
//        如果数字包含7或者是7的倍数，输出”过”
        for (int n = 1; n <= 100; n++) {
            if (n % 10 == 7 || n / 10 % 10 == 7 || n % 7 == 0){
                System.out.println("过");
                continue;
            }
            System.out.println(n);
        }
    }
}
