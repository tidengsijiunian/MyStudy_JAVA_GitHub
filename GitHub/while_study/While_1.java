package while_study;

public class While_1 {
    public static void main(String[] args) {
        //while与for的区别：
        //for：知道循环多少次
        //while：知道结束条件
        int i = 10;
        int n = 1;
        while (n <= 10){
            System.out.println("循环第" + n + "次");
            n++;
        }
    }
}
