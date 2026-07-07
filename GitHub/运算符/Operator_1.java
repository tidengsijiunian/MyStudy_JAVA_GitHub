package 运算符;

public class Operator_1 {
    public static void main(String[] args) {
        //练习一:
        byte b = 100;
        short s = 200;
        double d = 20.3;
        //请说出下面代码在计算的时候，类型转换的情况
        double result1 = b + s + d;
        //从数值类型从小到大排列是：byte<short<int<long<float<double
        //byte和short都先转换为int类型进行计算
        //double=byte+short+double
        //double=int+int+double
        //在计算过程中再把小的类型转换成大的类型：
        //double=double+double+double
        System.out.println(result1);
    }
}
