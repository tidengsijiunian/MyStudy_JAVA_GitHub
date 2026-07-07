package Method_Study;

import java.util.Scanner;

public class Method_7_Study {
    public static void main(String[] args) {
//        作业2:计算班级分数
//        班主任需要统计10名学生的数学成绩(0-100分)，
//        计算及格率，平均分，并找出最高分。
//        要求1:键盘录入10名学生的成绩，存入数组。
//        超出范围，提示“成绩无效，请重新输入”
//        要求2:定义方法，求及格人数，根据及格人数，求及格率。
//        要求3:定义方法求总分，根据总分求平均分
//        要求4:定义方法求最大值。


//          arr里面装的是10个学生的成绩数据
        int arr[] = input();

//          及格率的数据现在在dou里面
        double dou = PassRete(arr);

//          score里面现在装的是平均分
        int score = Average(arr);

//          max里面现在放的是最高的分数
        int max = Maximum (arr);

        System.out.print("班级10个同学的成绩分别为:");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + ",");
        }
        System.out.println();
        System.out.println("10个同学的及格率为：" + dou + "%," + "平均分为：" + score + ",最高分为：" + max);
        System.out.println("一口气完成整个程序MVP结算动画.mp4");
    }

    public static int[] input() {
        Scanner scanner = new Scanner(System.in);
        int t[] = new int[10];
        System.out.println("请输入10名同学的成绩，0~100以内：");
        for (int i = 0; i < t.length; i++) {
            while (true) {
                int n = scanner.nextInt();
                if (n >= 0 && n <= 100) {
                    t[i] = n;
                    break;
                }else {
                    System.out.println("超出范围，请重新输入：");
                }
            }
        }
        return t;
    }
    public static double PassRete(int [] array){
//       要求2:定义方法，求及格人数，根据及格人数，求及格率。
//       及格人数统计
        double passcount = 0.0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] >= 60){
                passcount++;
            }
        }
        double passrete = (passcount / array.length) * 100;
        return passrete;
    }
    public static int Average(int [] arr){
//          要求3:定义方法求总分，根据总分求平均分
        int sum = 0;
        for (int i1 = 0; i1 < arr.length; i1++) {
            sum += arr[i1];
        }
        int average = (sum / arr.length);
        return average;
    }
    public static int Maximum(int [] arr){
//           要求4:定义方法求最大值。
        int max1 = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (max1 <= arr[i]){
                max1 = arr[i];
            }
        }
        return max1;
    }
}