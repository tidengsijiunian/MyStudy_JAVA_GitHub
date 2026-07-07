package FoR;

public class If_qiantao_1 {
    public static void main(String[] args) {
//                打印4行5列的
//                *****
//                *****
//                *****
//                *****
//                限定:每次只能输出一个
        for (int i = 1;i <= 4;i++){
            for (int n = 1;n <= 5;n++){
                System.out.print("*");
                if (n == 5){
                    System.out.println();
                }

            }
        }
    }
}
