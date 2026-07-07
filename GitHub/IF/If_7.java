package IF;

import java.util.Scanner;

public class If_7 {
    public static void main(String[] args) {
//        需求:定义一个小数表示考试成绩判断学生的考试成绩，
//        如果大于等于60分输出通过，否则不通过。
        System.out.println("请输入考试成绩");
        Scanner sc = new Scanner(System.in);
        int score = sc.nextInt();
        if (score >= 60) {
            System.out.println("考试通过");
        } else {
            System.out.println("未通过");
        }
    }
}
