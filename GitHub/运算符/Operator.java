package 运算符;

public class Operator {
    public static void main(String[] args) {
        int a = 10, b = 3;
        System.out.println("a + b = " + (a + b));  // 加法: 13
        System.out.println("a - b = " + (a - b));  // 减法: 7
        System.out.println("a * b = " + (a * b));  // 乘法: 30
        System.out.println("a / b = " + (a / b));  // 除法: 3
        System.out.println("a % b = " + (a % b));  // 取余: 1

        /*
        a += 5;// 相当于 a = a + 5
        a -= 3;// 相当于 a = a - 3
        a *= 2;// 相当于 a = a * 2
        a /= 2;// 相当于 a = a / 2
        a %= 3;// 相当于 a = a % 3
        */

        System.out.println();
        System.out.println("条件运算符");
        // 条件运算符
        // 格式：条件 ? 表达式1 : 表达式2
        int c = 20,d = 10;
        int max = c > d ? c : d;//三元运算符，因为他有3个操作数，所以也叫三元运算符
        //判断c是否大于d，如果是则将c的数值赋值给max，如果不是则将d的值赋值给max
        System.out.println("max的值为：" + max);
        System.out.println(c > d ? "c大于d" : "c不大于d");
        // 输出: c大于d

        System.out.println();
        System.out.println("比较运算符");
        //比较运算符
        int e = 15,f = 20;
        System.out.println(e > f);
        // 输出: false
        System.out.println(e < f);
        // 输出: true
        System.out.println(e >= 15);
        //输出：true
        System.out.println(e <= 14);
        //输出：false
        System.out.println(e == 15);
        //输出：true
        System.out.println(e != 15);
        //输出：false

        System.out.println();
        System.out.println("逻辑运算符：逻辑非；逻辑与；逻辑或");
        //逻辑运算符
        int x = 10,y = 20;
        if(x >= 10 && y <= 20){
            System.out.println("x大于等于10，并且y小于等于20");
        }

        if(x >= 10 || y <= 5){
            System.out.println("x大于等于10，或者y小于等于5，满足其一条件为真");
        }

        if(x != 10 || y != 5){
            System.out.println("x不等于10，或者y不等于5，满足其一条件为真");
        }
    }
}
