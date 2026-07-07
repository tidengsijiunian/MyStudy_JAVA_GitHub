package FoR;

public class For_1 {
     public static void main(String[] args) {

        System.out.println("基础for循环查看\n");
        for(int i = 1;i <= 10; i++){
            //定义数值变量i 给它赋值1，如果i小于等于10就会进行循环，i++在循环结束时会自增1
            System.out.println("i的数值是" + i);
            //查看每次循环i的数值是多少
        }



        System.out.println("\n字符串数组的赋值和输出\n");
        String[] sz = {"湖","北","省","武","汉","市"};
        for(int xh = 1;xh <sz.length;xh++){
            //.length的作用是返回数组有几个数值例如sz里面有6个数值就会返回为6
            System.out.println("第" +xh  + "次循环,输出:" +sz[xh]);
            //sz[xh]下标访问数组元素，给字符串数组每个元素一个编号
        }



        //foreach增强for循环的俗称，each：逐个处理的逻辑
        System.out.println("\n增强for循环\n");
        String[] s ={"刘","思","琪","大","坏","蛋"};
        //创建一个字符串数组名字叫s赋予内容
        int count = 0;
        //计数
        for(String js : s){
            //临时给取到的值起个名字叫js，：s是指从字符串数组s里面取
            count++;
            //循环计数，第一次循环时给count(0)+1
            System.out.print("第" +count  + "次循环,输出:");
            System.out.print(js + '\n');
            //输出取到的值，输出完结束这次循环开始下次循环
            // println会在内部自动换行，使用print就不会自动换行
            // 在第二个打印输出完当前字符后输出一次换行符，便于阅读
        }



        //倒着输出
        System.out.println("\n倒着输出s\n");
        String[] e = {"倒","着","输","出"};
        int count2 = 0;
        for(int count1 = e.length -1;count1>=0;count1--){
            count2++;
            System.out.print("第" +count2  + "次循环,输出第" +count1 + "个字符:");
            System.out.print(e[count1] +'\n');
            
        }



        //多变量for循环，同时管理两个编号
        //当前拿的第几个，这个下标是哪个字符
        System.out.println("\n多变量循环\n");
        String[] d = {"修","改","代","码"};
        for(int sum = 0,sum1 = 1;sum < d.length;sum++,sum1++){
            //s.lenght返回的是s字符串数组有几个数值
            //sum用于记录S字符串数组下标，sum1用于记录当前读取到第几个字符
            System.out.println("第" + sum1 + "个字符是" + d[sum]);
        }



        //无限for循环
        System.out.println("\n无限for循环（限制10）\n");
        int wxxh = 0;
        for(;;){
            wxxh++;
            System.out.println("循环次数：" + wxxh);
            if (wxxh>=10) {
                break;
            }
        }



        //空体for循环
        //用于计数，等待条件满足
        System.out.println("\n计数,空体for循环\n");
        int kt = 0;
        for(int a = 1; a<= 20;kt+= a,a++);
        System.out.print("1~20的和" + kt );



        //嵌套for循环
        System.out.println("\n嵌套for循环实现九九乘法表\t");
        for(int b = 1;b <= 9;b++){
            for(int c = 1;c <= b;c++){
                System.out.println(c + "x" + b + "=" + (b*c) + '\t');
            }
            System.out.println();
        }



        //二维数组输出
        String[][] provcity ={
            //String[][]代表声明这是一个二维数组，数组里还包含数组是一个集合
            //provcity是省市的简写
            {"湖北","武汉"},//数组中的第一个数组
            {"黑龙江","哈尔滨"},//以此类推为第二个数组
            {"广东","广州"},
            {"福建","厦门"}
        };
        for(String[] arr : provcity){//增强for来循环输出二维数组
            //取出一个数组“{"湖北","武汉"}”起一个名称叫arr，：provcity代表从这个数组中取出
            //在这时他依然是一个数组，那么需要再一次把这个数组拆开输出
            for (String add : arr) {
            //从上面第一次取出来的数组{"湖北","武汉"}取出第一个值起名称叫做add，：arr是指从arr中取出    
                System.out.println(add + " ");
                /*输出一次“湖北”，然后打印一个空格
                打印完回到for(String add : arr)
                再次从{"湖北","武汉"}数组中取出第二个值输出“武汉”
                结束for(String add : arr)*/
            }
            System.out.println();
            //结束for(String add : arr)输出一次换行，因为println系统自带换行
            //回到for(String[] arr : provcity)
            //取出第二个数组{"黑龙江","哈尔滨"}继续循环
        }
     }
}