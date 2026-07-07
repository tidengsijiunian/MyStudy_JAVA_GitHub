package Method_Study;

public class Method_4 {
    public static void main(String[] args) {
        //打印99乘法表
        PrintTable();
        System.out.println("-------------------------------------------------------------");
        PrintTable2();
    }
    public static void PrintTable(){
        for (int i = 1; i <= 9; i++) {
            for (int i1 = i; i1 <= 9; i1++) {
                System.out.print(i + "*" + i1 + "=" + (i1 * i) + "\t");
            }
            System.out.println();
        }
        return;
    }
    public static void PrintTable2(){
        for (int i = 1; i <= 9; i++) {
            for (int i1 = 1; i1 <= i; i1++) {
                System.out.print(i + "*" + i1 + "=" + (i1 * i) + "\t");
            }
            System.out.println();
        }
        return;
    }
}
