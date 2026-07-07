public class Zifuleixing {
    public static void main(String[] args) {
        System.out.println("-----数值类型-----");
        //数值类型
        byte b = 127;//byte 类型只能赋值-128 ~ 127
        System.out.println(b);
        int i = 20;
        System.out.println(i);
        short s = 10;
        System.out.println(s);
        long L = 1000L;//long 数据类型在值的后面要添加“L”
        System.out.println(L);
        //数值类型一共有四种byte int short long 
        System.out.println("-----浮点数-----");
        //浮点数据类型(小数)
        float f =180.2F;//float 同long一样要在后面加上F
        double d =153.2;
        System.out.println(f);
        System.out.println(d);
        //字符类型
        System.out.println("-----字符类型-----");
        char c = '晏';
        //单个字符要用单引号
        System.out.println(c);
        //如果想输出多个字符可以使用引用多个字符的string
        String name = "刘思琪";//注意：在任何情况下String中的“S”一定要大写
        System.out.println(name);
        //布尔类型(只能输出ture 或者 false)
        System.out.println("-----布尔类型-----");
        boolean bo = false;
        boolean bo2 = true;
        System.out.println(bo);
        System.out.println(bo2);
    }    
}
