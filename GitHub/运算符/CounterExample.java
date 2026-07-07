// 每隔3次执行某个操作
package 运算符;

public class CounterExample {
    public static void main(String[] args) {
        // 要求：演示每隔3次执行某个操作

        // 循环从counter=1开始，直到counter=15结束，每次循环counter增加1
        for (int counter = 1; counter <= 15; counter++) {
            // 每次循环都先输出当前是第几次循环
            System.out.print("第" + counter + "次循环 ");

            // 判断当前counter是否能被3整除（即counter除以3的余数是否为0）
            if (counter % 3 == 0) {
                // 如果能被3整除，则输出特殊操作提示
                System.out.println("- 执行特殊操作");
            } else {
                // 如果不能被3整除，则只换行不输出特殊信息
                System.out.println();
            }
        }
    }
}

