package FoR;

public class If_qiantao_4 {
    public static void main(String[] args) {
//        打印梯形
//          ***
//         *****
//        *******
//        限定:每次只能输出一个*
            for (int i = 1;i <= 3;i++){
                for (int n = i;n <= 2;n++){
                    System.out.print(" ");
                }
                for (int j = 1;j <= 2 * i + 1;j++){
                    System.out.print("*");
                }
                System.out.println();
            }
    }
}
