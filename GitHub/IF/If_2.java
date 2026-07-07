package IF;

import java.util.Scanner;

public class If_2 {
    public static void main(String[] args) {
        //多层if判断
        /*输入一个成绩，
        如果成绩大于等于95则输出A+，
        如果成绩大于等于90，则输出A，
        如果成绩大于等于80，则输出B，
        如果成绩大于等于70，则输出C，
        如果成绩大于等于60，则输出D,
        如果成绩小于60，则输出D- */
        System.out.println("请输入成绩：");
        for(int a = 1;a <= 6; a++){
            Scanner scoreScanner = new Scanner(System.in);
            int grade = scoreScanner.nextInt();
            if(grade>=95){
                System.out.println("A+");
            }
            else if(grade>=90 && grade<95){
                System.out.println("A");
            }
            else if(grade>=80 && grade<90){
                System.out.println("B");
            }
            else if(grade>=70 && grade<80){
                System.out.println("C");
            }
            else if(grade>=60 && grade<70){
                System.out.println("D");
            }
            else {
                System.out.println("D-");
            }
        }
    }
}
