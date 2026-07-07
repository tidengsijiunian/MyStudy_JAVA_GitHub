package Method_Study;

import java.util.Scanner;

public class Method_6_Study {
    public static void main(String[] args) {
//        作业1:评委打分
//        跳水比赛有五个评委打分，分数在0~100之间。最终得分会去掉一个最高分，
//        去掉一个最低分，剩余的分数再求平均数，改平均数为选手最终得分。
//        要求1:利用键盘录入5个整数存入数组当中，如果分数超出范围需要重新录入
//        要求2:定义方法分别求数组的最大值和最小值
//        要求3:计算五名评委的总分
//        要求4:总分-最大值-最小值，求选手最终平均分

//      初始化变量用于存放
        int score = 0;
        int GetSum = 0;
        int max = 0;
        int min = 0;

        //录入评委评分
//        调用 input() 方法
//        这个方法内部会执行键盘录入的逻辑，
//        让用户输入五个分数，并存入一个数组。
//        把这个数组返回，赋值给 arr
//        现在 arr 就是我录入的五个分数。
        int arr [] = input();

        //找最大最小值
//        调用 MaxMin(arr)
//        把 arr 传进去。这个方法内部会遍历 arr，
//        找出最大值和最小值，然后返回一个新的数组，
//        这个数组有两个元素：[最大值, 最小值]。
//        返回的数组赋值给 array
//        然后从 array 中取出第一个元素赋给 max，
//        第二个元素赋给 min。
        int array [] = MaxMin(arr);
        max = array[0];
        min = array[1];

//         计算总分
//        调用 sum(arr)
//        把 arr 传进去。
//        这个方法内部会把数组所有元素加起来，并返回总和。
//        把返回值赋给 score
        score = sum(arr);

        //计算去掉最大值最小值的平均值
        GetSum = (score - max - min) / (arr.length - 2);
        System.out.println("最终得分平均分为：" + GetSum + ",总分为：" + score);

    }
    public static int[] input(){
//        要求1:利用键盘录入5个整数存入数组当中，如果分数超出范围需要重新录入
        Scanner scanner = new Scanner(System.in);
        int arr [] = new int[5];
        System.out.println("请输入5个整数，要求在0~100之间：");
        for (int i = 0; i < arr.length; i++) {
            while (true){
                int in = scanner.nextInt();
                if (in >= 0 && in <= 100){
                    arr[i] = in;
                    break;
                }else {
                    System.out.println("超出范围，请重新输入：");
                }
            }
        }
        scanner.close();
        return arr;
    }
    public static int [] MaxMin(int arr []){
//        要求2:定义方法分别求数组的最大值和最小值
        int max = arr[0];
        int min = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max){
                max = arr[i];
            }
            if (arr[i] < min){
                min = arr[i];
            }
        }
        return new int[]{max, min};
    }
    public static int sum(int arr2 []){
        int score = 0;
        for (int i = 0; i < arr2.length; i++) {
            score += arr2[i];
        }
        return score;
    }
}