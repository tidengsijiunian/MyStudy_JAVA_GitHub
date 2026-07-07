package FoR;

public class If_qiantao_5 {
    public static void main(String[] args) {
//                打印菱形
//                  *
//                 ***
//                *****
//               *******
//                *****
//                 ***
//                  *
        for (int i = 1; i <= 4; i++) {
            for (int n = i;n <= 4 - 1;n++){
                System.out.print(" ");
            }
            for (int j = 1;j <= 2 * i - 1;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        for (int b = 1;b <= 3;b++){
            for (int t = 1;t <= b;t++){
                System.out.print(" ");
            }
            for (int c = 1;c <= 2 * (4 - b) - 1;c++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
