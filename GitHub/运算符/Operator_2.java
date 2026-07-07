package 运算符;

public class Operator_2 {
    public static void main(String[] args) {
        //字符运算
        char c1 = 'a';
        int c2 = 1;
        System.out.println(c1+c2);
        //char类型和int类型进行运算时，char类型会被转换为int类型
        //char类型转换为int类型时，会将字符的ASCII码值作为int类型进行计算
        System.out.println("c1的ASCII码值为："+(int)c1);
        //(int)c1为强制类型转换，将char类型转换为int类型



        //字符串运算
        //字符串只有“+”的运算，没有其他操作
        //任意数据加字符串都是拼接，产生一个新的字符串
        System.out.println("字符串运算：");
        String str1 = "hello";
        String str2 = "world";
        System.out.println(str1+str2);



        int num1 = 10,num2 = 8;
        //char ch1 = '岁';
        System.out.println("10+8+" + "岁=");
        System.out.println(num1+num2+"岁\n" + "从左往右计算10+8=");
        System.out.println("10+8+岁+1+2");
        System.out.println(num1+num2+"岁"+1+2);
        System.out.println("“10+8+岁”已经构成字符串，后续+1+2也会构成字符串进行拼接");

    }
}
